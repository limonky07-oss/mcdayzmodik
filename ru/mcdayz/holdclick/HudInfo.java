package ru.mcdayz.holdclick;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class HudInfo {
   private static final Minecraft mc = Minecraft.func_71410_x();

   @SubscribeEvent
   public void onRenderOverlay(RenderGameOverlayEvent.Text event) {
      if (mc.field_71439_g != null && mc.field_71441_e != null) {
         FontRenderer fr = mc.field_71466_p;
         new ScaledResolution(mc);
         int y = 2;
         if (Settings.showFPS) {
            int fps = Minecraft.func_175610_ah();
            String fpsText = "FPS: " + fps;
            int color = fps >= 60 ? -11141291 : (fps >= 30 ? -171 : -43691);
            fr.func_175063_a(fpsText, 2.0F, (float)y, color);
            y += 10;
         }

         if (Settings.showCoords) {
            int x = (int)mc.field_71439_g.field_70165_t;
            int yPos = (int)mc.field_71439_g.field_70163_u;
            int z = (int)mc.field_71439_g.field_70161_v;
            String coordsText = String.format("XYZ: %d / %d / %d", x, yPos, z);
            fr.func_175063_a(coordsText, 2.0F, (float)y, -1);
            y += 10;
            String direction = this.getDirection();
            fr.func_175063_a("Направление: " + direction, 2.0F, (float)y, -1);
            y += 10;
         }

         if (Settings.showSpeed) {
            double deltaX = mc.field_71439_g.field_70165_t - mc.field_71439_g.field_70169_q;
            double deltaZ = mc.field_71439_g.field_70161_v - mc.field_71439_g.field_70166_s;
            double speed = Math.sqrt(deltaX * deltaX + deltaZ * deltaZ) * (double)20.0F;
            String speedText = String.format("Скорость: %.2f б/с", speed);
            fr.func_175063_a(speedText, 2.0F, (float)y, -1);
            y += 10;
         }

         if (Settings.showPing && mc.field_71439_g.field_71174_a != null) {
            int ping = 0;

            try {
               ping = mc.field_71439_g.field_71174_a.func_175102_a(mc.field_71439_g.func_110124_au()).func_178853_c();
            } catch (Exception var12) {
            }

            String pingText = "Ping: " + ping + "ms";
            int color = ping < 50 ? -11141291 : (ping < 100 ? -171 : -43691);
            fr.func_175063_a(pingText, 2.0F, (float)y, color);
         }

      }
   }

   private String getDirection() {
      float yaw = mc.field_71439_g.field_70177_z % 360.0F;
      if (yaw < 0.0F) {
         yaw += 360.0F;
      }

      if (!((double)yaw >= (double)337.5F) && !((double)yaw < (double)22.5F)) {
         if ((double)yaw >= (double)22.5F && (double)yaw < (double)67.5F) {
            return "Юго-Запад";
         } else if ((double)yaw >= (double)67.5F && (double)yaw < (double)112.5F) {
            return "Запад [-X]";
         } else if ((double)yaw >= (double)112.5F && (double)yaw < (double)157.5F) {
            return "Северо-Запад";
         } else if ((double)yaw >= (double)157.5F && (double)yaw < (double)202.5F) {
            return "Север [-Z]";
         } else if ((double)yaw >= (double)202.5F && (double)yaw < (double)247.5F) {
            return "Северо-Восток";
         } else {
            return (double)yaw >= (double)247.5F && (double)yaw < (double)292.5F ? "Восток [+X]" : "Юго-Восток";
         }
      } else {
         return "Юг [+Z]";
      }
   }
}
