package ru.mcdayz.holdclick.gui;

public class ButtonSetting extends Setting<Void> {
   private final Runnable action;

   public ButtonSetting(String name, Runnable action) {
      super(name, (Object)null);
      this.action = action;
   }

   public void execute() {
      if (this.action != null) {
         this.action.run();
      }

   }

   public Void get() {
      return null;
   }

   public void set(Void value) {
   }
}
