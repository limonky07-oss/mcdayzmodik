package ru.mcdayz.holdclick.framework;

public enum MenuCategory {
   COMBAT("БОЙ"),
   MOVEMENT("ДВИЖЕНИЕ"),
   VISUALS("ВИЗУАЛ"),
   PLAYER("ИГРОК"),
   OTHER("РАЗНОЕ");

   private final String name;

   private MenuCategory(String name) {
      this.name = name;
   }

   public String getName() {
      return this.name;
   }
}
