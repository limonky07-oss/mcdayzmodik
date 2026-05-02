package ru.mcdayz.holdclick.framework;

public class Timer {
   private long lastTime = System.currentTimeMillis();

   public boolean hasReached(long delay) {
      return System.currentTimeMillis() - this.lastTime >= delay;
   }

   public void reset() {
      this.lastTime = System.currentTimeMillis();
   }
}
