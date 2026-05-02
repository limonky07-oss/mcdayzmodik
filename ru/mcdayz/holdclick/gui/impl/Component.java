package ru.mcdayz.holdclick.gui.impl;

import ru.mcdayz.holdclick.gui.Panel;

public class Component implements IBuilder {
   private float x;
   private float y;
   private float width;
   private float height;
   private Panel panel;

   public float getX() {
      return this.x;
   }

   public void setX(float x) {
      this.x = x;
   }

   public float getY() {
      return this.y;
   }

   public void setY(float y) {
      this.y = y;
   }

   public float getWidth() {
      return this.width;
   }

   public void setWidth(float width) {
      this.width = width;
   }

   public float getHeight() {
      return this.height;
   }

   public void setHeight(float height) {
      this.height = height;
   }

   public Panel getPanel() {
      return this.panel;
   }

   public void setPanel(Panel panel) {
      this.panel = panel;
   }

   public boolean isHovered(float mouseX, float mouseY) {
      return mouseX >= this.x && mouseX <= this.x + this.width && mouseY >= this.y && mouseY <= this.y + this.height;
   }

   public boolean isHovered(float mouseX, float mouseY, float height) {
      return mouseX >= this.x && mouseX <= this.x + this.width && mouseY >= this.y && mouseY <= this.y + height;
   }

   public boolean isVisible() {
      return true;
   }
}
