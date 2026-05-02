package ru.mcdayz.holdclick.gui;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;

public class DisplayUtils {
   public static void drawRoundedRect(float x, float y, float width, float height, float radius, int color) {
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

   private static void drawCorner(float x, float y, float radius, int startAngle, BufferBuilder buffer) {
      for(int i = 0; i <= 90; i += 10) {
         double angle = Math.toRadians((double)(startAngle + i));
         buffer.func_181662_b((double)x + Math.sin(angle) * (double)radius, (double)y + Math.cos(angle) * (double)radius, (double)0.0F).func_181675_d();
      }

   }

   public static void drawCircle(float x, float y, float radius, int color) {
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
      bufferbuilder.func_181668_a(6, DefaultVertexFormats.field_181705_e);
      bufferbuilder.func_181662_b((double)x, (double)y, (double)0.0F).func_181675_d();

      for(int i = 0; i <= 360; i += 10) {
         double angle = Math.toRadians((double)i);
         bufferbuilder.func_181662_b((double)x + Math.sin(angle) * (double)radius, (double)y + Math.cos(angle) * (double)radius, (double)0.0F).func_181675_d();
      }

      tessellator.func_78381_a();
      GlStateManager.func_179098_w();
      GlStateManager.func_179084_k();
      GlStateManager.func_179121_F();
   }

   public static void drawShadowCircle(float x, float y, float radius, int color) {
      drawCircle(x, y, radius, color);
   }
}
