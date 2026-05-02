package ru.mcdayz.holdclick.framework;

public class Animation {
   private long duration;
   private float value;
   private float targetValue;
   private long startTime;
   private boolean running;

   public Animation(long duration) {
      this.duration = duration;
      this.value = 0.0F;
      this.targetValue = 0.0F;
      this.startTime = System.currentTimeMillis();
   }

   public void update(float target) {
      if (this.targetValue != target) {
         this.targetValue = target;
         this.startTime = System.currentTimeMillis();
         this.running = true;
      }

      if (this.running) {
         long elapsed = System.currentTimeMillis() - this.startTime;
         float progress = Math.min(1.0F, (float)elapsed / (float)this.duration);
         this.value += (this.targetValue - this.value) * progress;
         if (progress >= 1.0F) {
            this.value = this.targetValue;
            this.running = false;
         }
      }

   }

   public float getValue() {
      return this.value;
   }

   public void setValue(float value) {
      this.value = value;
      this.targetValue = value;
   }

   public float getTargetValue() {
      return this.targetValue;
   }

   public void setDuration(long duration) {
      this.duration = duration;
   }
}
