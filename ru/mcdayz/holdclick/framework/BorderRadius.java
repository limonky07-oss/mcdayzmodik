package ru.mcdayz.holdclick.framework;

public class BorderRadius {
   public final float topLeft;
   public final float topRight;
   public final float bottomRight;
   public final float bottomLeft;

   public BorderRadius(float topLeft, float topRight, float bottomRight, float bottomLeft) {
      this.topLeft = topLeft;
      this.topRight = topRight;
      this.bottomRight = bottomRight;
      this.bottomLeft = bottomLeft;
   }

   public static BorderRadius all(float radius) {
      return new BorderRadius(radius, radius, radius, radius);
   }
}
