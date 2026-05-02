package ru.mcdayz.holdclick.framework;

public enum ModuleCategory {
   COMBAT("БОЙ"),
   VISUAL("ВИЗУАЛ"),
   PLAYER("НИК"),
   MISC("РАЗНОЕ");

   private final String name;

   private ModuleCategory(String name) {
      this.name = name;
   }

   public String getName() {
      return this.name;
   }
}
