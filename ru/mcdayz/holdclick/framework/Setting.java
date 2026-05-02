package ru.mcdayz.holdclick.framework;

public class Setting {
   private final String name;
   private boolean visible = true;

   public Setting(String name) {
      this.name = name;
   }

   public String getName() {
      return this.name;
   }

   public boolean isVisible() {
      return this.visible;
   }

   public void setVisible(boolean visible) {
      this.visible = visible;
   }
}
