package ru.mcdayz.holdclick;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.GlStateManager.DestFactor;
import net.minecraft.client.renderer.GlStateManager.SourceFactor;
import net.minecraft.init.SoundEvents;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent.ElementType;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent.Phase;

@Mod(
   modid = "lowhealthalert",
   name = "Low Health Alert",
   version = "1.0",
   acceptedMinecraftVersions = "[1.12.2]"
)
public class LowHealthAlertMod {
   private static Configuration config;
   private float healthThreshold;
   private float overlayRed;
   private float overlayGreen;
   private float overlayBlue;
   private float overlayAlpha;
   private boolean soundEnabled;
   private float soundPitch;
   private boolean hasPlayedSound = false;

   @EventHandler
   public void preInit(FMLPreInitializationEvent event) {
      config = new Configuration(event.getSuggestedConfigurationFile());
      this.syncConfig();
      MinecraftForge.EVENT_BUS.register(this);
   }

   private void syncConfig() {
      config.load();
      this.healthThreshold = config.getFloat("Threshold", "General", 4.0F, 0.5F, 20.0F, "При каком ХП срабатывает (в полусердечках)");
      this.soundEnabled = config.getBoolean("EnableSound", "Sound", true, "Играть ли звук тотема");
      this.soundPitch = config.getFloat("SoundPitch", "Sound", 1.0F, 0.5F, 2.0F, "Тональность звука");
      this.overlayRed = config.getFloat("Red", "Color", 0.0F, 0.0F, 1.0F, "Красный (0-1)");
      this.overlayGreen = config.getFloat("Green", "Color", 0.0F, 0.0F, 1.0F, "Зеленый (0-1)");
      this.overlayBlue = config.getFloat("Blue", "Color", 1.0F, 0.0F, 1.0F, "Синий (0-1)");
      this.overlayAlpha = config.getFloat("Alpha", "Color", 0.3F, 0.0F, 1.0F, "Прозрачность (0-1)");
      if (config.hasChanged()) {
         config.save();
      }

   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent event) {
      if (event.phase == Phase.END && event.player.field_70170_p.field_72995_K) {
         Minecraft mc = Minecraft.func_71410_x();
         if (mc.field_71439_g != null) {
            float currentHealth = mc.field_71439_g.func_110143_aJ();
            if (currentHealth <= this.healthThreshold) {
               if (!this.hasPlayedSound) {
                  if (this.soundEnabled) {
                     mc.field_71439_g.func_184185_a(SoundEvents.field_191263_gW, 1.0F, this.soundPitch);
                  }

                  this.hasPlayedSound = true;
               }
            } else {
               this.hasPlayedSound = false;
            }

         }
      }
   }

   @SubscribeEvent
   public void onRenderOverlay(RenderGameOverlayEvent.Post event) {
      if (event.getType() == ElementType.ALL) {
         Minecraft mc = Minecraft.func_71410_x();
         if (mc.field_71439_g != null && mc.field_71439_g.func_110143_aJ() <= this.healthThreshold) {
            this.renderColorOverlay(event.getResolution().func_78326_a(), event.getResolution().func_78328_b());
         }
      }

   }

   private void renderColorOverlay(int width, int height) {
      GlStateManager.func_179097_i();
      GlStateManager.func_179132_a(false);
      GlStateManager.func_179147_l();
      GlStateManager.func_187428_a(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_SRC_ALPHA, SourceFactor.ONE, DestFactor.ZERO);
      GlStateManager.func_179131_c(this.overlayRed, this.overlayGreen, this.overlayBlue, this.overlayAlpha);
      GlStateManager.func_179118_c();
      Gui.func_73734_a(0, 0, width, height, this.getHexColor());
      GlStateManager.func_179141_d();
      GlStateManager.func_179084_k();
      GlStateManager.func_179132_a(true);
      GlStateManager.func_179126_j();
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
   }

   private int getHexColor() {
      int a = (int)(this.overlayAlpha * 255.0F) << 24;
      int r = (int)(this.overlayRed * 255.0F) << 16;
      int g = (int)(this.overlayGreen * 255.0F) << 8;
      int b = (int)(this.overlayBlue * 255.0F);
      return a | r | g | b;
   }
}
