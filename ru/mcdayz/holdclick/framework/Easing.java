package ru.mcdayz.holdclick.framework;

public enum Easing {
   LINEAR,
   BAKEK,
   BAKEK_BACK,
   BAKEK_SMALLER,
   BAKEK_SIZE,
   FIGMA_EASE_IN_OUT,
   QUARTIC_OUT,
   SINE_IN_OUT;

   public float apply(float x) {
      switch (this) {
         case LINEAR:
            return x;
         case BAKEK:
         case BAKEK_SMALLER:
         case BAKEK_SIZE:
            return (float)((double)1.0F - Math.pow((double)(1.0F - x), (double)3.0F));
         case BAKEK_BACK:
            float c1 = 1.70158F;
            float c3 = c1 + 1.0F;
            return 1.0F + c3 * (float)Math.pow((double)(x - 1.0F), (double)3.0F) + c1 * (float)Math.pow((double)(x - 1.0F), (double)2.0F);
         case FIGMA_EASE_IN_OUT:
            return x < 0.5F ? 2.0F * x * x : (float)((double)1.0F - Math.pow((double)(-2.0F * x + 2.0F), (double)2.0F) / (double)2.0F);
         case QUARTIC_OUT:
            return (float)((double)1.0F - Math.pow((double)(1.0F - x), (double)4.0F));
         case SINE_IN_OUT:
            return (float)(-(Math.cos(Math.PI * (double)x) - (double)1.0F) / (double)2.0F);
         default:
            return x;
      }
   }
}
