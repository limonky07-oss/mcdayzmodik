package ru.mcdayz.holdclick.framework;

public abstract class MenuScreen {
   protected final Animation menuAnimation = new Animation(500L);
   protected boolean closing = true;

   public Animation getMenuAnimation() {
      return this.menuAnimation;
   }

   public boolean isClosing() {
      return this.closing;
   }

   public void setClosing(boolean closing) {
      this.closing = closing;
   }

   public abstract void render(int var1, int var2, float var3);

   public void onMouseClicked(double mouseX, double mouseY, int button) {
   }

   public void onMouseReleased(double mouseX, double mouseY, int button) {
   }

   public void onKeyPressed(int keyCode, int scanCode, int modifiers) {
   }

   public void charTyped(char chr, int modifiers) {
   }
}
