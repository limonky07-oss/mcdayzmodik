package ru.mcdayz.holdclick.gui;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class SliderSetting extends Setting<Float> {
   public final float min;
   public final float max;
   public final float increment;
   private final Supplier<Float> getter;
   private final Consumer<Float> setter;

   public SliderSetting(String name, float min, float max, float increment, Supplier<Float> getter, Consumer<Float> setter) {
      super(name, getter.get());
      this.min = min;
      this.max = max;
      this.increment = increment;
      this.getter = getter;
      this.setter = setter;
   }

   public Float get() {
      return (Float)this.getter.get();
   }

   public void set(Float value) {
      this.setter.accept(value);
      this.value = value;
   }
}
