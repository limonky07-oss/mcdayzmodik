package ru.mcdayz.holdclick.framework;

public class ColorAnimation {
   private ColorRGBA value;
   private ColorRGBA targetValue;
   private long duration;
   private Easing easing;
   private long startTime;
   private boolean animating;

   public ColorAnimation(long duration, ColorRGBA initialValue, Easing easing) {
      this.duration = duration;
      this.easing = easing;
      this.value = initialValue;
      this.targetValue = initialValue;
   }

   public void update(ColorRGBA target) {
      if (this.targetValue != target) {
         this.targetValue = target;
         this.startTime = System.currentTimeMillis();
         this.animating = true;
      }

      if (this.animating) {
         long elapsed = System.currentTimeMillis() - this.startTime;
         float progress = Math.min(1.0F, (float)elapsed / (float)this.duration);
         float easedProgress = this.easing.apply(progress);
         this.value = this.value.mix(this.targetValue, easedProgress);
         if (progress >= 1.0F) {
            this.value = this.targetValue;
            this.animating = false;
         }
      }

   }

   public ColorRGBA getColor() {
      return this.value;
   }
}
