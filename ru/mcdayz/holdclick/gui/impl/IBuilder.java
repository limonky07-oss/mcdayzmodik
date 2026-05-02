package ru.mcdayz.holdclick.gui.impl;

public interface IBuilder {
   default void render(float mouseX, float mouseY) {
   }

   default void mouseClick(float mouseX, float mouseY, int mouse) {
   }

   default void charTyped(char codePoint, int modifiers) {
   }

   default void mouseRelease(float mouseX, float mouseY, int mouse) {
   }

   default void keyPressed(int key, int scanCode, int modifiers) {
   }
}
