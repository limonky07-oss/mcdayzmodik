package ru.mcdayz.holdclick;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.CPacketHeldItemChange;
import net.minecraft.network.play.client.CPacketPlayerTryUseItem;
import net.minecraft.util.EnumHand;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent.Phase;
import org.lwjgl.input.Keyboard;

@Mod(
   modid = "quickstairs",
   name = "Quick Stairs",
   version = "10.0",
   clientSideOnly = true,
   acceptedMinecraftVersions = "[1.12.2]"
)
public class QuickStairsMod {
   private static final Minecraft mc = Minecraft.func_71410_x();
   private final Random random = new Random();
   public static boolean isRunning = false;
   private boolean wasJungleDown = false;
   private boolean wasSandstoneDown = false;
   private boolean wasTwoDown = false;
   private State state;
   private int tickCounter;
   private int swapBackAttempts;
   private int originalSlot;
   private int targetSlot;
   private boolean usedItem;
   private Field delayTimerField;
   private boolean delayTimerResolved;
   private Method rightClickMouseMethod;
   private boolean rightClickResolved;

   public QuickStairsMod() {
      this.state = QuickStairsMod.State.IDLE;
      this.tickCounter = 0;
      this.swapBackAttempts = 0;
      this.originalSlot = -1;
      this.targetSlot = -1;
      this.usedItem = false;
      this.delayTimerField = null;
      this.delayTimerResolved = false;
      this.rightClickMouseMethod = null;
      this.rightClickResolved = false;
   }

   @EventHandler
   public void init(FMLInitializationEvent event) {
      MinecraftForge.EVENT_BUS.register(this);
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent event) {
      if (event.phase == Phase.END) {
         if (mc.field_71439_g != null && mc.field_71441_e != null) {
            if (mc.field_71462_r != null) {
               if (this.state != QuickStairsMod.State.IDLE) {
                  this.forceSwapBack();
                  this.fullReset();
               }

            } else {
               this.handleKeys();
               this.processStateMachine();
            }
         } else {
            this.fullReset();
         }
      }
   }

   private void handleKeys() {
      if (this.state == QuickStairsMod.State.IDLE) {
         if (CtrlAttackMacro.isRunning) {
            MacroLogger.logWarning("QuickStairsMod", "Blocked by CtrlAttackMacro.isRunning");
         } else {
            boolean jungle = KeyBindings.quickStairsJungle.func_151470_d();
            if (jungle && !this.wasJungleDown) {
               MacroLogger.logActivation("QuickStairsMod", "Jungle key (R)");
               this.startSequence(Settings.quickStairsSlot2);
            }

            this.wasJungleDown = jungle;
            boolean sandstone = KeyBindings.quickStairsSandstone.func_151470_d();
            if (sandstone && !this.wasSandstoneDown) {
               MacroLogger.logActivation("QuickStairsMod", "Sandstone key (B)");
               this.startSequence(Settings.quickStairsSlot3);
            }

            this.wasSandstoneDown = sandstone;
            boolean twoPressed = Keyboard.isKeyDown(3);
            if (twoPressed && !this.wasTwoDown) {
               MacroLogger.logActivation("QuickStairsMod", "Key 2");
               this.startSequence(Settings.quickStairsSlot1);
            }

            this.wasTwoDown = twoPressed;
         }
      }
   }

   private void startSequence(int slot) {
      this.originalSlot = Settings.quickStairsReturnSlot;
      this.targetSlot = slot;
      this.tickCounter = 0;
      this.swapBackAttempts = 0;
      this.usedItem = false;
      isRunning = true;
      MacroLogger.logInfo("QuickStairsMod", String.format("Starting: targetSlot=%d returnSlot=%d", this.targetSlot, this.originalSlot));
      if (slot != mc.field_71439_g.field_71071_by.field_70461_c) {
         this.forceSlot(slot);
         this.state = QuickStairsMod.State.WAIT_SWAP;
      } else {
         this.state = QuickStairsMod.State.PRE_USE;
      }

   }

   private void processStateMachine() {
      switch (this.state) {
         case IDLE:
            return;
         case WAIT_SWAP:
            ++this.tickCounter;
            if (mc.field_71439_g.field_71071_by.field_70461_c != this.targetSlot) {
               this.forceSlot(this.targetSlot);
            }

            int swapWaitTicks = Settings.quickStairsSwapWaitTicks;
            if (Settings.quickStairsRandomizeTimings) {
               swapWaitTicks += this.random.nextInt(2);
            }

            if (this.tickCounter >= swapWaitTicks) {
               if (mc.field_71439_g.field_71071_by.field_70461_c == this.targetSlot) {
                  MacroLogger.logMacroState("QuickStairsMod", "WAIT_SWAP->PRE_USE", String.format("Slot confirmed after %d ticks", this.tickCounter));
                  this.tickCounter = 0;
                  this.state = QuickStairsMod.State.PRE_USE;
               } else if (this.tickCounter >= swapWaitTicks + 4) {
                  MacroLogger.logWarning("QuickStairsMod", "WAIT_SWAP timeout - aborting");
                  this.forceSwapBack();
                  this.fullReset();
               }
            }
            break;
         case PRE_USE:
            ++this.tickCounter;
            this.resetDelayTimer();
            int preUseTicks = Settings.quickStairsPreUseTicks;
            if (Settings.quickStairsRandomizeTimings) {
               preUseTicks += this.random.nextInt(2);
            }

            if (this.tickCounter >= preUseTicks) {
               this.tickCounter = 0;
               this.state = QuickStairsMod.State.USE_ITEM;
            }
            break;
         case USE_ITEM:
            this.resetDelayTimer();
            if (!this.usedItem) {
               if (mc.field_71439_g.field_71071_by.field_70461_c != this.targetSlot) {
                  this.forceSlot(this.targetSlot);
                  MacroLogger.logWarning("QuickStairsMod", "USE_ITEM: Wrong slot, forcing again");
                  break;
               }

               ItemStack heldItem = mc.field_71439_g.func_184614_ca();
               if (heldItem.func_190926_b()) {
                  MacroLogger.logError("QuickStairsMod", "USE_ITEM: No item in hand!", (Throwable)null);
                  this.forceSwapBack();
                  this.fullReset();
                  break;
               }

               MacroLogger.logInfo("QuickStairsMod", "Using item: " + heldItem.func_82833_r());
               int packetCount = Settings.quickStairsSafeMode ? Settings.quickStairsUsePackets : 5;
               MacroLogger.logPacket("QuickStairsMod", "CPacketPlayerTryUseItem", String.format("Sending %dx use packets (safeMode=%s)", packetCount, Settings.quickStairsSafeMode));

               for(int i = 0; i < packetCount; ++i) {
                  mc.field_71439_g.field_71174_a.func_147297_a(new CPacketPlayerTryUseItem(EnumHand.MAIN_HAND));
               }

               this.callRightClickMouse();
               this.usedItem = true;
            }

            ++this.tickCounter;
            int useTicks = Settings.quickStairsUseTicks;
            if (Settings.quickStairsRandomizeTimings) {
               useTicks += this.random.nextInt(2);
            }

            if (this.tickCounter >= useTicks) {
               MacroLogger.logMacroState("QuickStairsMod", "USE_ITEM->POST_USE", String.format("Used for %d ticks", this.tickCounter));
               this.tickCounter = 0;
               this.state = QuickStairsMod.State.POST_USE;
            }
            break;
         case POST_USE:
            ++this.tickCounter;
            int postUseTicks = Settings.quickStairsPostUseTicks;
            if (Settings.quickStairsRandomizeTimings) {
               postUseTicks += this.random.nextInt(2);
            }

            if (this.tickCounter >= postUseTicks) {
               this.tickCounter = 0;
               this.swapBackAttempts = 0;
               this.state = QuickStairsMod.State.SWAP_BACK;
            }
            break;
         case SWAP_BACK:
            if (this.originalSlot != -1 && this.originalSlot != mc.field_71439_g.field_71071_by.field_70461_c) {
               this.forceSlot(this.originalSlot);
               ++this.swapBackAttempts;
               ++this.tickCounter;
               if (mc.field_71439_g.field_71071_by.field_70461_c == this.originalSlot) {
                  MacroLogger.logMacroState("QuickStairsMod", "SWAP_BACK->VERIFY_BACK", String.format("Return slot confirmed after %d attempts", this.swapBackAttempts));
                  this.tickCounter = 0;
                  this.state = QuickStairsMod.State.VERIFY_BACK;
               } else if (this.swapBackAttempts >= Settings.quickStairsSwapBackMaxAttempts) {
                  MacroLogger.logWarning("QuickStairsMod", String.format("SWAP_BACK: max attempts reached (%d)", this.swapBackAttempts));
                  this.forceSlot(this.originalSlot);
                  this.tickCounter = 0;
                  this.state = QuickStairsMod.State.VERIFY_BACK;
               }
            } else {
               MacroLogger.logMacroState("QuickStairsMod", "SWAP_BACK->VERIFY_BACK", "Already on return slot");
               this.tickCounter = 0;
               this.state = QuickStairsMod.State.VERIFY_BACK;
            }
            break;
         case VERIFY_BACK:
            ++this.tickCounter;
            if (mc.field_71439_g.field_71071_by.field_70461_c != this.originalSlot && this.originalSlot != -1) {
               this.forceSlot(this.originalSlot);
            }

            int verifyTicks = Settings.quickStairsSwapBackTicks;
            if (Settings.quickStairsRandomizeTimings) {
               verifyTicks += this.random.nextInt(2);
            }

            if (this.tickCounter >= verifyTicks) {
               if (mc.field_71439_g.field_71071_by.field_70461_c != this.originalSlot && this.originalSlot != -1) {
                  this.forceSlot(this.originalSlot);
               }

               MacroLogger.logCompletion("QuickStairsMod", mc.field_71439_g.field_71071_by.field_70461_c == this.originalSlot, "Sequence completed");
               this.fullReset();
            }
      }

   }

   private void forceSlot(int slot) {
      if (mc.field_71439_g != null && mc.field_71439_g.field_71174_a != null) {
         int oldSlot = mc.field_71439_g.field_71071_by.field_70461_c;
         mc.field_71439_g.field_71071_by.field_70461_c = slot;
         mc.field_71439_g.field_71174_a.func_147297_a(new CPacketHeldItemChange(slot));
         MacroLogger.logSlotChange("QuickStairsMod", oldSlot, slot, mc.field_71439_g.field_71071_by.field_70461_c == slot);
      }
   }

   private void forceSwapBack() {
      if (this.originalSlot != -1) {
         this.forceSlot(this.originalSlot);
      }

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
            this.rightClickMouseMethod.invoke(mc);
         } catch (Exception var2) {
         }
      }

   }

   private void fullReset() {
      MacroLogger.logInfo("QuickStairsMod", "Full reset triggered");
      this.state = QuickStairsMod.State.IDLE;
      this.tickCounter = 0;
      this.originalSlot = -1;
      this.targetSlot = -1;
      this.swapBackAttempts = 0;
      this.usedItem = false;
      isRunning = false;
   }

   private void resetDelayTimer() {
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
            this.delayTimerField.setInt(mc, 0);
         } catch (Exception var2) {
         }
      }

   }

   private static enum State {
      IDLE,
      WAIT_SWAP,
      PRE_USE,
      USE_ITEM,
      POST_USE,
      SWAP_BACK,
      VERIFY_BACK;
   }
}
