package ru.mcdayz.holdclick;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import org.lwjgl.opengl.GL11;

public class Tracers {
   private static final Minecraft mc = Minecraft.func_71410_x();

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent event) {
      if (Settings.tracersEnabled) {
         if (mc.field_71439_g != null && mc.field_71441_e != null) {
            double playerX = mc.field_71439_g.field_70142_S + (mc.field_71439_g.field_70165_t - mc.field_71439_g.field_70142_S) * (double)event.getPartialTicks();
            double playerY = mc.field_71439_g.field_70137_T + (mc.field_71439_g.field_70163_u - mc.field_71439_g.field_70137_T) * (double)event.getPartialTicks();
            double playerZ = mc.field_71439_g.field_70136_U + (mc.field_71439_g.field_70161_v - mc.field_71439_g.field_70136_U) * (double)event.getPartialTicks();
            GlStateManager.func_179094_E();
            GlStateManager.func_179090_x();
            GlStateManager.func_179097_i();
            GlStateManager.func_179140_f();
            GlStateManager.func_179147_l();
            GlStateManager.func_179112_b(770, 771);
            GL11.glLineWidth(Settings.tracerWidth);
            GL11.glBegin(1);

            for(EntityPlayer player : mc.field_71441_e.field_73010_i) {
               if (player != mc.field_71439_g && !player.field_70128_L) {
                  double x = player.field_70142_S + (player.field_70165_t - player.field_70142_S) * (double)event.getPartialTicks() - playerX;
                  double y = player.field_70137_T + (player.field_70163_u - player.field_70137_T) * (double)event.getPartialTicks() - playerY;
                  double z = player.field_70136_U + (player.field_70161_v - player.field_70136_U) * (double)event.getPartialTicks() - playerZ;
                  float health = player.func_110143_aJ() / player.func_110138_aP();
                  float r = 1.0F - health;
                  float b = 0.0F;
                  GL11.glColor4f(r, health, b, Settings.tracerAlpha);
                  GL11.glVertex3d((double)0.0F, (double)mc.field_71439_g.func_70047_e(), (double)0.0F);
                  GL11.glVertex3d(x, y + (double)player.func_70047_e(), z);
               }
            }

            GL11.glEnd();
            GlStateManager.func_179126_j();
            GlStateManager.func_179098_w();
            GlStateManager.func_179084_k();
            GlStateManager.func_179121_F();
         }
      }
   }
}
