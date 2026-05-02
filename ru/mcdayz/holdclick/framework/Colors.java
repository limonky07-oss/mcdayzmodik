package ru.mcdayz.holdclick.framework;

public class Colors {
   public static final int WHITE = -1;
   public static final int BLACK = -16777216;
   public static final int ACCENT = -6860801;

   public static int getTextColor() {
      return -1;
   }

   public static int getBackgroundColor() {
      return -15198176;
   }

   public static int getAdditionalColor() {
      return -15790316;
   }

   public static int getSeparatorColor() {
      return -14013899;
   }

   public static int mulAlpha(int color, float alpha) {
      int a = (int)((float)(color >> 24 & 255) * alpha);
      return a << 24 | color & 16777215;
   }

   public static int mix(int color1, int color2, float ratio) {
      int a1 = color1 >> 24 & 255;
      int r1 = color1 >> 16 & 255;
      int g1 = color1 >> 8 & 255;
      int b1 = color1 & 255;
      int a2 = color2 >> 24 & 255;
      int r2 = color2 >> 16 & 255;
      int g2 = color2 >> 8 & 255;
      int b2 = color2 & 255;
      int a = (int)((float)a1 + (float)(a2 - a1) * ratio);
      int r = (int)((float)r1 + (float)(r2 - r1) * ratio);
      int g = (int)((float)g1 + (float)(g2 - g1) * ratio);
      int b = (int)((float)b1 + (float)(b2 - b1) * ratio);
      return a << 24 | r << 16 | g << 8 | b;
   }

   public static int withAlpha(int color, float alpha) {
      return (int)(alpha * 255.0F) << 24 | color & 16777215;
   }
}
