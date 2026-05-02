package ru.mcdayz.holdclick.gui;

public class Animation {
   private double value = (double)0.0F;
   private double target = (double)0.0F;
   private double speed = 0.15;

   public Animation animate(double target, double speed) {
      this.target = target;
      this.speed = speed;
      return this;
   }

   public void update() {
      if (Math.abs(this.value - this.target) > 0.001) {
         double delta = (this.target - this.value) * this.speed;
         this.value += delta;
         if (Math.abs(this.value - this.target) < 0.01) {
            this.value = this.target;
         }
      } else {
         this.value = this.target;
      }

   }

   public double getValue() {
      return this.value;
   }

   public void setValue(double value) {
      this.value = value;
      this.target = value;
   }
}
