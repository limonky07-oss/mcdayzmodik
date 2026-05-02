package ru.mcdayz.holdclick.gui;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class Module {
   private final String name;
   private final Supplier<Boolean> enabledGetter;
   private final Consumer<Boolean> enabledSetter;
   private final List<Setting<?>> settings = new ArrayList();
   private final Animation animation = new Animation();
   private int bind = 0;

   public Module(String name, Supplier<Boolean> enabledGetter, Consumer<Boolean> enabledSetter) {
      this.name = name;
      this.enabledGetter = enabledGetter;
      this.enabledSetter = enabledSetter;
   }

   public String getName() {
      return this.name;
   }

   public boolean isEnabled() {
      return (Boolean)this.enabledGetter.get();
   }

   public void toggle() {
      this.enabledSetter.accept(!this.isEnabled());
   }

   public Animation getAnimation() {
      this.animation.animate(this.isEnabled() ? (double)1.0F : (double)0.0F, 0.2);
      return this.animation;
   }

   public List<Setting<?>> getSettings() {
      return this.settings;
   }

   public void addSetting(Setting<?> setting) {
      this.settings.add(setting);
   }

   public int getBind() {
      return this.bind;
   }

   public void setBind(int bind) {
      this.bind = bind;
   }
}
