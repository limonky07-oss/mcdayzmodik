package ru.mcdayz.holdclick.gui;

import java.util.function.Supplier;

public abstract class Setting<T> {
   protected final String name;
   protected T value;
   protected Supplier<Boolean> visible = () -> true;

   public Setting(String name, T defaultValue) {
      this.name = name;
      this.value = defaultValue;
   }

   public String getName() {
      return this.name;
   }

   public T get() {
      return this.value;
   }

   public void set(T value) {
      this.value = value;
   }

   public Supplier<Boolean> getVisible() {
      return this.visible;
   }

   public void setVisible(Supplier<Boolean> visible) {
      this.visible = visible;
   }
}
