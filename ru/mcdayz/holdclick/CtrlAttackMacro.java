package ru.mcdayz.holdclick;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.network.play.client.CPacketHeldItemChange;
import net.minecraft.network.play.client.CPacketPlayerDigging;
import net.minecraft.network.play.client.CPacketPlayerTryUseItem;
import net.minecraft.network.play.client.CPacketPlayerDigging.Action;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent.ElementType;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent.Phase;

public class CtrlAttackMacro {
   private final Minecraft mc = Minecraft.func_71410_x();
   private final Random random = new Random();
   public static boolean isRunning = false;
   private boolean wasPressed = false;
   private State state;
   private int tickCounter;
   private int forceAttempts;
   private long cooldownStartTime;
   private long lastActivationTime;
   private static final long COOLDOWN_MS = 0L;
   private Field delayTimerField;
   private boolean delayTimerResolved;
   private Method rightClickMouseMethod;
   private boolean rightClickResolved;

   public CtrlAttackMacro() {
      this.state = CtrlAttackMacro.State.IDLE;
      this.tickCounter = 0;
      this.forceAttempts = 0;
      this.cooldownStartTime = 0L;
      this.lastActivationTime = 0L;
      this.delayTimerField = null;
      this.delayTimerResolved = false;
      this.rightClickMouseMethod = null;
      this.rightClickResolved = false;
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent event) {
      if (event.phase == Phase.END) {
         if (this.mc.field_71439_g != null && this.mc.field_71441_e != null) {
            if (this.mc.field_71462_r != null) {
               if (this.state != CtrlAttackMacro.State.IDLE) {
                  this.bruteForceSlot(2);
                  this.hardReset();
               }

               this.wasPressed = KeyBindings.awpMacro.func_151470_d();
            } else {
               this.handleInput();
               this.runStateMachine();
            }
         } else {
            this.hardReset();
         }
      }
   }

   private void handleInput() {
      boolean ctrl = KeyBindings.awpMacro.func_151470_d();
      if (ctrl && !this.wasPressed) {
         if (QuickStairsMod.isRunning) {
            MacroLogger.logWarning("CtrlAttackMacro", "Blocked by QuickStairsMod.isRunning");
            this.wasPressed = ctrl;
            return;
         }

         long currentTime = System.currentTimeMillis();
         if (currentTime - this.lastActivationTime < Settings.awpMinActivationDelayMs) {
            MacroLogger.logWarning("CtrlAttackMacro", String.format("Too soon: %dms since last activation (min: %dms)", currentTime - this.lastActivationTime, Settings.awpMinActivationDelayMs));
            this.wasPressed = ctrl;
            return;
         }

         if (this.state == CtrlAttackMacro.State.IDLE) {
            this.lastActivationTime = currentTime;
            MacroLogger.logActivation("CtrlAttackMacro", "KeyPress");
            this.kickoff();
         }
      }

      this.wasPressed = ctrl;
   }

   private void kickoff() {
      this.tickCounter = 0;
      this.forceAttempts = 0;
      this.state = CtrlAttackMacro.State.FORCE_SLOT0;
      isRunning = true;
      MacroLogger.logInfo("CtrlAttackMacro", String.format("Starting sequence: slot %d -> %d", Settings.awpMacroSlotFrom, Settings.awpMacroSlotTo));
      this.bruteForceSlot(Settings.awpMacroSlotFrom);
   }

   private void runStateMachine() {
      switch (this.state) {
         case IDLE:
            return;
         case FORCE_SLOT0:
            if (this.mc.field_71439_g.field_71071_by.field_70461_c != Settings.awpMacroSlotFrom) {
               this.bruteForceSlot(Settings.awpMacroSlotFrom);
               ++this.forceAttempts;
            }

            ++this.tickCounter;
            int requiredTicks = Settings.awpForceSlot0Ticks;
            if (Settings.awpRandomizeTimings) {
               requiredTicks += this.random.nextInt(2);
            }

            if (this.mc.field_71439_g.field_71071_by.field_70461_c == Settings.awpMacroSlotFrom && this.tickCounter >= requiredTicks) {
               MacroLogger.logMacroState("CtrlAttackMacro", "FORCE_SLOT0->SCOPE", String.format("Slot confirmed after %d ticks, %d attempts", this.tickCounter, this.forceAttempts));
               this.tickCounter = 0;
               this.state = CtrlAttackMacro.State.SCOPE;
            } else if (this.forceAttempts >= Settings.awpMaxForceAttempts) {
               MacroLogger.logWarning("CtrlAttackMacro", String.format("FORCE_SLOT0 failed: max attempts reached (%d)", this.forceAttempts));
               this.bruteForceSlot(Settings.awpMacroSlotTo);
               this.hardReset();
            }
            break;
         case SCOPE:
            this.killDelay();
            // Вызываем прицеливание каждый тик для более надежного открытия прицела
            this.doRightClick();
            ++this.tickCounter;
            int scopeTicks = Settings.awpScopeTicks;
            if (Settings.awpRandomizeTimings) {
               scopeTicks += this.random.nextInt(2);
            }

            if (this.tickCounter >= scopeTicks) {
               MacroLogger.logMacroState("CtrlAttackMacro", "SCOPE->SHOOT", String.format("Scoped for %d ticks", this.tickCounter));
               this.tickCounter = 0;
               this.state = CtrlAttackMacro.State.SHOOT;
            }
            break;
         case SHOOT:
            this.killDelay();
            this.doLeftClick();
            ++this.tickCounter;
            int shootTicks = Settings.awpShootTicks;
            if (Settings.awpRandomizeTimings) {
               shootTicks += this.random.nextInt(2);
            }

            if (this.tickCounter >= shootTicks) {
               MacroLogger.logMacroState("CtrlAttackMacro", "SHOOT->FORCE_SLOT2", String.format("Shot for %d ticks", this.tickCounter));
               this.tickCounter = 0;
               this.forceAttempts = 0;
               this.state = CtrlAttackMacro.State.FORCE_SLOT2;
            }
            break;
         case FORCE_SLOT2:
            if (this.mc.field_71439_g.field_71071_by.field_70461_c != Settings.awpMacroSlotTo) {
               this.bruteForceSlot(Settings.awpMacroSlotTo);
               ++this.forceAttempts;
            }

            ++this.tickCounter;
            int returnTicks = Settings.awpForceSlot2Ticks;
            if (Settings.awpRandomizeTimings) {
               returnTicks += this.random.nextInt(2);
            }

            if (this.mc.field_71439_g.field_71071_by.field_70461_c == Settings.awpMacroSlotTo && this.tickCounter >= returnTicks) {
               MacroLogger.logMacroState("CtrlAttackMacro", "FORCE_SLOT2->COOLDOWN", String.format("Return slot confirmed after %d ticks, %d attempts", this.tickCounter, this.forceAttempts));
               this.cooldownStartTime = System.currentTimeMillis();
               this.state = CtrlAttackMacro.State.COOLDOWN;
            } else if (this.forceAttempts >= Settings.awpMaxForceAttempts) {
               MacroLogger.logWarning("CtrlAttackMacro", String.format("FORCE_SLOT2 failed: max attempts reached (%d)", this.forceAttempts));
               this.bruteForceSlot(Settings.awpMacroSlotTo);
               this.cooldownStartTime = System.currentTimeMillis();
               this.state = CtrlAttackMacro.State.COOLDOWN;
            }
            break;
         case COOLDOWN:
            if (this.mc.field_71439_g.field_71071_by.field_70461_c != Settings.awpMacroSlotTo) {
               MacroLogger.logWarning("CtrlAttackMacro", "COOLDOWN: Not on return slot, forcing again");
               this.bruteForceSlot(Settings.awpMacroSlotTo);
            }

            MacroLogger.logCompletion("CtrlAttackMacro", true, "Normal completion");
            this.hardReset();
      }

   }

   private void doRightClick() {
      if (this.mc.field_71439_g != null) {
         // Увеличено количество пакетов для более надежного прицеливания
         int packetCount = Settings.awpSafeMode ? Settings.awpScopePackets : 18;
         MacroLogger.logPacket("CtrlAttackMacro", "CPacketPlayerTryUseItem", String.format("Sending %dx scope packets (safeMode=%s)", packetCount, Settings.awpSafeMode));

         for(int i = 0; i < packetCount; ++i) {
            this.mc.field_71439_g.field_71174_a.func_147297_a(new CPacketPlayerTryUseItem(EnumHand.MAIN_HAND));
         }

         // Увеличено количество вызовов для более стабильного прицеливания
         int reflectionCalls = Settings.awpSafeMode ? 2 : 5;

         for(int i = 0; i < reflectionCalls; ++i) {
            this.callRightClickMouse();
         }

      }
   }

   private void doLeftClick() {
      if (this.mc.field_71439_g != null) {
         BlockPos pos = this.mc.field_71439_g.func_180425_c();
         EnumFacing face = this.mc.field_71439_g.func_174811_aO();
         // Увеличено количество пакетов для более надежного выстрела
         int packetCount = Settings.awpSafeMode ? Settings.awpShootPackets : 18;
         MacroLogger.logPacket("CtrlAttackMacro", "CPacketPlayerDigging", String.format("Sending %dx shoot packets at %s facing %s (safeMode=%s)", packetCount, pos, face, Settings.awpSafeMode));

         for(int i = 0; i < packetCount; ++i) {
            this.mc.field_71439_g.field_71174_a.func_147297_a(new CPacketPlayerDigging(Action.START_DESTROY_BLOCK, pos, face));
            this.mc.field_71439_g.field_71174_a.func_147297_a(new CPacketPlayerDigging(Action.STOP_DESTROY_BLOCK, pos, face));
         }

         int swingCount = Settings.awpSafeMode ? 2 : 3;

         for(int i = 0; i < swingCount; ++i) {
            this.mc.field_71439_g.func_184609_a(EnumHand.MAIN_HAND);
         }

      }
   }

   private void bruteForceSlot(int slot) {
      if (this.mc.field_71439_g != null && this.mc.field_71439_g.field_71174_a != null) {
         int oldSlot = this.mc.field_71439_g.field_71071_by.field_70461_c;
         this.mc.field_71439_g.field_71071_by.field_70461_c = slot;
         int packetCount = Settings.awpSafeMode ? Settings.awpSlotChangePackets : 3;

         for(int i = 0; i < packetCount; ++i) {
            this.mc.field_71439_g.field_71174_a.func_147297_a(new CPacketHeldItemChange(slot));
         }

         MacroLogger.logSlotChange("CtrlAttackMacro", oldSlot, slot, this.mc.field_71439_g.field_71071_by.field_70461_c == slot);
      }
   }

   private void hardReset() {
      MacroLogger.logInfo("CtrlAttackMacro", "Hard reset triggered");
      this.state = CtrlAttackMacro.State.IDLE;
      this.tickCounter = 0;
      this.forceAttempts = 0;
      isRunning = false;
   }

   private void callRightClickMouse() {
      if (!this.rightClickResolved) {
         this.rightClickResolved = true;

         try {
            try {
               this.rightClickMouseMethod = Minecraft.class.getDeclaredMethod("rightClickMouse");
            } catch (NoSuchMethodException var3) {
               this.rightClickMouseMethod = Minecraft.class.getDeclaredMethod("func_147121_ag");
            }

            this.rightClickMouseMethod.setAccessible(true);
         } catch (Exception var4) {
            this.rightClickMouseMethod = null;
         }
      }

      if (this.rightClickMouseMethod != null) {
         try {
            this.rightClickMouseMethod.invoke(this.mc);
         } catch (Exception var2) {
         }
      }

   }

   @SubscribeEvent
   public void onRenderGameOverlay(RenderGameOverlayEvent.Text event) {
      if (event.getType() == ElementType.TEXT) {
         if (this.mc.field_71439_g != null && this.cooldownStartTime != 0L) {
            long passed = System.currentTimeMillis() - this.cooldownStartTime;
            if (passed >= 0L) {
               this.cooldownStartTime = 0L;
            } else {
               double remainingSec = (double)(0L - passed) / (double)1000.0F;
               String text = String.format("%.1f s", remainingSec);
               int color;
               if (passed < 500L) {
                  color = -52429;
               } else if (passed < 1000L) {
                  color = -205;
               } else {
                  color = -13369549;
               }

               ScaledResolution res = new ScaledResolution(this.mc);
               FontRenderer fr = this.mc.field_71466_p;
               int x = res.func_78326_a() / 2 - fr.func_78256_a(text) / 2;
               int y = res.func_78328_b() / 2 + 30;
               fr.func_175063_a(text, (float)x, (float)y, color);
            }
         }
      }
   }

   private void killDelay() {
      if (!this.delayTimerResolved) {
         this.delayTimerResolved = true;

         try {
            try {
               this.delayTimerField = Minecraft.class.getDeclaredField("rightClickDelayTimer");
            } catch (NoSuchFieldException var3) {
               this.delayTimerField = Minecraft.class.getDeclaredField("field_71467_ac");
            }

            this.delayTimerField.setAccessible(true);
         } catch (Exception var4) {
            this.delayTimerField = null;
         }
      }

      if (this.delayTimerField != null) {
         try {
            this.delayTimerField.setInt(this.mc, 0);
         } catch (Exception var2) {
         }
      }

   }

   private static enum State {
      IDLE,
      FORCE_SLOT0,
      SCOPE,
      SHOOT,
      FORCE_SLOT2,
      COOLDOWN;
   }
}
