package ru.mcdayz.holdclick.framework;

public class ColorRGBA {
   public static final ColorRGBA WHITE = new ColorRGBA(255.0F, 255.0F, 255.0F);
   private final float r;
   private final float g;
   private final float b;
   private final float a;

   public ColorRGBA(float r, float g, float b) {
      this(r, g, b, 255.0F);
   }

   public ColorRGBA(float r, float g, float b, float a) {
      this.r = r / 255.0F;
      this.g = g / 255.0F;
      this.b = b / 255.0F;
      this.a = a / 255.0F;
   }

   public int toInt() {
      return (int)(this.a * 255.0F) << 24 | (int)(this.r * 255.0F) << 16 | (int)(this.g * 255.0F) << 8 | (int)(this.b * 255.0F);
   }

   public ColorRGBA withAlpha(float alpha) {
      return new ColorRGBA(this.r * 255.0F, this.g * 255.0F, this.b * 255.0F, alpha);
   }

   public ColorRGBA mulAlpha(float multiplier) {
      return new ColorRGBA(this.r * 255.0F, this.g * 255.0F, this.b * 255.0F, this.a * 255.0F * multiplier);
   }

   public ColorRGBA mix(ColorRGBA other, float ratio) {
      float newR = this.r + (other.r - this.r) * ratio;
      float newG = this.g + (other.g - this.g) * ratio;
      float newB = this.b + (other.b - this.b) * ratio;
      float newA = this.a + (other.a - this.a) * ratio;
      return new ColorRGBA(newR * 255.0F, newG * 255.0F, newB * 255.0F, newA * 255.0F);
   }

   public float getAlpha() {
      return this.a;
   }
}
