package ru.mcdayz.holdclick.framework;

import java.util.ArrayList;
import java.util.List;

public class Module {
   private final String name;
   private final String description;
   private final ModuleCategory category;
   private boolean enabled;
   private int key = -1;
   private final List<Setting> settings = new ArrayList();

   public Module(String name, String description, ModuleCategory category, boolean enabled) {
      this.name = name;
      this.description = description;
      this.category = category;
      this.enabled = enabled;
   }

   public String getName() {
      return this.name;
   }

   public String getDescription() {
      return this.description;
   }

   public ModuleCategory getCategory() {
      return this.category;
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public int getKey() {
      return this.key;
   }

   public List<Setting> getSettings() {
      return this.settings;
   }

   public void setEnabled(boolean enabled) {
      this.enabled = enabled;
   }

   public void setKey(int key) {
      this.key = key;
   }

   public void toggle() {
      this.enabled = !this.enabled;
   }

   public void addSetting(Setting setting) {
      this.settings.add(setting);
   }
}
