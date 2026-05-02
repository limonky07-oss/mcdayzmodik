package ru.mcdayz.holdclick;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.play.client.CPacketAnimation;
import net.minecraft.network.play.client.CPacketPlayerDigging;
import net.minecraft.network.play.client.CPacketPlayerDigging.Action;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent.Phase;
import org.lwjgl.input.Mouse;

@Mod(
   modid = "mcdayzholdclick",
   name = "McDayZ",
   version = "777.0",
   acceptedMinecraftVersions = "[1.12.2]"
)
public class Main {
   public static Main instance;
   public Minecraft mc = Minecraft.func_71410_x();
   private long lastVisualSwing = 0L;
   private long lastNormalClick = 0L;
   private int lastSlot = -1;

   @EventHandler
   public void init(FMLInitializationEvent event) {
      if (event.getSide().isClient()) {
      }

   }

   @EventHandler
   public void preInit(FMLPreInitializationEvent event) {
      instance = this;
      Config.init(event.getModConfigurationDirectory());
      MacroLogger.init(event.getModConfigurationDirectory());
      KeyBindings.register();
      this.registerModules();
   }

   private void registerModules() {
      ModuleManager.registerModule(this);
      ModuleManager.registerModules(new EventTimers(), new WeaponScanner(), new PlayerAlerts());
      ModuleManager.registerModules(new RDropMacro(), new CtrlAttackMacro(), new QuickStairsMod());
      ModuleManager.registerModules(new NametagRenderer(), new BrightNametags(), new HitMarker());
      ModuleManager.registerModules(new NameSpoofer(), new NameReplacer());
      ModuleManager.registerModules(new TabHider(), new ChatBackground(), new ScoreboardHider());
      ModuleManager.registerModules(new ChestSorter(), new HudInfo());
      ModuleManager.registerModules(new AutoSprint(), new ChestStealer());
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent event) {
      if (event.phase == Phase.START && this.mc.field_71439_g != null && this.mc.field_71441_e != null && this.mc.field_71462_r == null) {
         int currentSlot = this.mc.field_71439_g.field_71071_by.field_70461_c;
         if (Mouse.isButtonDown(0) && Settings.holdclickEnabled) {
            if (currentSlot == 0) {
               // Для слота 0 (AWP) - максимальная скорость без задержки
               this.sendDiggingPackets();
            } else {
               long now = System.currentTimeMillis();
               // Увеличен базовый CPS для более быстрой работы
               float cps = Settings.currentCPS > 0.0F ? Settings.currentCPS : 20.0F;
               // Уменьшена задержка между кликами
               if ((float)(now - this.lastNormalClick) >= 1000.0F / cps) {
                  this.sendDiggingPackets();
                  this.lastNormalClick = now;
               }
            }
         }

      }
   }

   private void sendDiggingPackets() {
      NetHandlerPlayClient connection = this.mc.func_147114_u();
      if (connection != null) {
         connection.func_147297_a(new CPacketAnimation(EnumHand.MAIN_HAND));
         long now = System.currentTimeMillis();
         if (now - this.lastVisualSwing >= 1000L) {
            this.mc.field_71439_g.func_184609_a(EnumHand.MAIN_HAND);
            this.lastVisualSwing = now;
         }

         // Увеличено количество пакетов для более быстрой работы
         int digCount = (int)Settings.digSpamCount;
         for(int i = 0; i < digCount; ++i) {
            BlockPos pos = this.mc.field_71439_g.func_180425_c();
            if (pos != null) {
               connection.func_147297_a(new CPacketPlayerDigging(Action.START_DESTROY_BLOCK, pos, this.mc.field_71439_g.func_174811_aO()));
               connection.func_147297_a(new CPacketPlayerDigging(Action.ABORT_DESTROY_BLOCK, pos, this.mc.field_71439_g.func_174811_aO()));
            }
         }

      }
   }

   @SubscribeEvent
   public void onKey(InputEvent.KeyInputEvent event) {
      if (KeyBindings.openGui.func_151468_f() && this.mc.field_71462_r == null) {
         this.mc.func_147108_a(new ClickGui());
      }

      if (KeyBindings.macroTimingsGui.func_151468_f() && this.mc.field_71462_r == null) {
         this.mc.func_147108_a(new GuiMacroTimings((GuiScreen)null));
      }

   }
}
