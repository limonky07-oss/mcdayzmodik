package ru.mcdayz.holdclick.gui;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class BooleanSetting extends Setting<Boolean> {
   private final Supplier<Boolean> getter;
   private final Consumer<Boolean> setter;

   public BooleanSetting(String name, Supplier<Boolean> getter, Consumer<Boolean> setter) {
      super(name, getter.get());
      this.getter = getter;
      this.setter = setter;
   }

   public Boolean get() {
      return (Boolean)this.getter.get();
   }

   public void set(Boolean value) {
      this.setter.accept(value);
      this.value = value;
   }
}
