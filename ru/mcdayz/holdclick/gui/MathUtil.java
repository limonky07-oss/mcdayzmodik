package ru.mcdayz.holdclick.gui;

public class MathUtil {
   public static float fast(float current, float target, float speed) {
      return Math.abs(current - target) < 0.001F ? target : current + (target - current) / speed;
   }

   public static float round(float value, float increment) {
      return (float)Math.round(value / increment) * increment;
   }

   public static boolean isHovered(float mouseX, float mouseY, float x, float y, float width, float height) {
      return mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
   }
}
