package ru.mcdayz.holdclick;

import java.awt.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;

public class RenderUtils {
   public static int getRainbow(int speed, int offset) {
      float hue = (float)((System.currentTimeMillis() + (long)offset) % (long)speed);
      return Color.HSBtoRGB(hue / (float)speed, 0.8F, 1.0F);
   }

   public static void drawRoundedRect(int x, int y, int width, int height, int radius, int color) {
      float a = (float)(color >> 24 & 255) / 255.0F;
      float r = (float)(color >> 16 & 255) / 255.0F;
      float g = (float)(color >> 8 & 255) / 255.0F;
      float b = (float)(color & 255) / 255.0F;
      if (a == 0.0F) {
         a = 1.0F;
      }

      GlStateManager.func_179094_E();
      GlStateManager.func_179090_x();
      GlStateManager.func_179147_l();
      GlStateManager.func_179112_b(770, 771);
      GlStateManager.func_179131_c(r, g, b, a);
      Tessellator tessellator = Tessellator.func_178181_a();
      BufferBuilder bufferbuilder = tessellator.func_178180_c();
      bufferbuilder.func_181668_a(9, DefaultVertexFormats.field_181705_e);
      drawCorner(x + radius, y + radius, radius, 180, bufferbuilder);
      drawCorner(x + radius, y + height - radius, radius, 90, bufferbuilder);
      drawCorner(x + width - radius, y + height - radius, radius, 0, bufferbuilder);
      drawCorner(x + width - radius, y + radius, radius, 270, bufferbuilder);
      tessellator.func_78381_a();
      GlStateManager.func_179098_w();
      GlStateManager.func_179084_k();
      GlStateManager.func_179121_F();
   }

   private static void drawCorner(int x, int y, int radius, int startAngle, BufferBuilder buffer) {
      for(int i = 0; i <= 90; i += 10) {
         double angle = Math.toRadians((double)(startAngle + i));
         buffer.func_181662_b((double)x + Math.sin(angle) * (double)radius, (double)y + Math.cos(angle) * (double)radius, (double)0.0F).func_181675_d();
      }

   }

   public static void drawLightning(double x, double y, double z, float pt, float r, float g, float b, float a) {
      Minecraft mc = Minecraft.func_71410_x();
      double dx = x - mc.func_175598_ae().field_78730_l;
      double dy = y - mc.func_175598_ae().field_78731_m;
      double dz = z - mc.func_175598_ae().field_78728_n;
      GlStateManager.func_179094_E();
      GlStateManager.func_179137_b(dx, dy, dz);
      GlStateManager.func_179090_x();
      GlStateManager.func_179147_l();
      GlStateManager.func_179097_i();
      GlStateManager.func_179112_b(770, 771);
      Tessellator tess = Tessellator.func_178181_a();
      BufferBuilder buf = tess.func_178180_c();
      buf.func_181668_a(3, DefaultVertexFormats.field_181706_f);
      double curX = (double)0.0F;
      double curY = (double)0.0F;
      double curZ = (double)0.0F;

      for(int i = 0; i < 8; ++i) {
         buf.func_181662_b(curX, curY, curZ).func_181666_a(r, g, b, a).func_181675_d();
         ++curY;
         curX += (Math.random() - (double)0.5F) * 0.8;
         curZ += (Math.random() - (double)0.5F) * 0.8;
      }

      tess.func_78381_a();
      GlStateManager.func_179126_j();
      GlStateManager.func_179098_w();
      GlStateManager.func_179121_F();
   }

   public static int toRGBA(float r, float g, float b, float a) {
      return (int)(a * 255.0F) << 24 | (int)(r * 255.0F) << 16 | (int)(g * 255.0F) << 8 | (int)(b * 255.0F);
   }
}
