package ru.mcdayz.holdclick.framework;

public class FieldAction {
   private final Runnable action;
   private final Runnable callback;

   public FieldAction(Runnable action, Runnable callback) {
      this.action = action;
      this.callback = callback;
   }

   public void execute() {
      if (this.action != null) {
         this.action.run();
      }

      if (this.callback != null) {
         this.callback.run();
      }

   }
}
