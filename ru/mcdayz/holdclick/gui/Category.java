package ru.mcdayz.holdclick.gui;

public enum Category {
   COMBAT("Combat"),
   MOVEMENT("Movement"),
   RENDER("Render"),
   PLAYER("Player"),
   MISC("Misc");

   private final String name;

   private Category(String name) {
      this.name = name;
   }

   public String getName() {
      return this.name;
   }
}
