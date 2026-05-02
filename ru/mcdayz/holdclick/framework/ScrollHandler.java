package ru.mcdayz.holdclick.framework;

public class ScrollHandler {
   private double value;
   private double targetValue;
   private double max;
   private final Animation animation = new Animation(300L);

   public void update() {
      if (this.value != this.targetValue) {
         double diff = this.targetValue - this.value;
         this.value += diff * 0.2;
         if (Math.abs(diff) < 0.1) {
            this.value = this.targetValue;
         }
      }

      this.value = Math.max((double)0.0F, Math.min(this.max, this.value));
      this.targetValue = Math.max((double)0.0F, Math.min(this.max, this.targetValue));
   }

   public void scroll(double amount) {
      this.targetValue -= amount * (double)15.0F;
   }

   public double getValue() {
      return this.value;
   }

   public void setMax(double max) {
      this.max = Math.max((double)0.0F, max);
   }

   public void reset() {
      this.value = (double)0.0F;
      this.targetValue = (double)0.0F;
   }
}
