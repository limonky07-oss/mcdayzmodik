package ru.mcdayz.holdclick.framework;

public enum MouseButton {
   LEFT(0),
   RIGHT(1),
   MIDDLE(2);

   private final int button;

   private MouseButton(int button) {
      this.button = button;
   }

   public int getButtonIndex() {
      return this.button;
   }

   public static MouseButton fromInt(int button) {
      switch (button) {
         case 0:
            return LEFT;
         case 1:
            return RIGHT;
         case 2:
            return MIDDLE;
         default:
            return LEFT;
      }
   }
}
