package ru.mcdayz.holdclick.framework;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import ru.mcdayz.holdclick.RenderUtils;
import ru.mcdayz.holdclick.Settings;

public class MenuPanel {
   private final MenuCategory category;
   private float x;
   private float y;
   private float width;
   private float height;
   private final List<ModuleComponent> moduleComponents = new ArrayList();
   private final ScrollHandler scrollHandler = new ScrollHandler();
   private ModuleComponent selectedModule;

   public MenuPanel(MenuCategory category) {
      this.category = category;
   }

   public void onInit() {
      this.moduleComponents.clear();
      switch (this.category) {
         case COMBAT:
            this.moduleComponents.add(new ModuleComponent("HoldClick", Settings.holdclickEnabled));
            this.moduleComponents.add(new ModuleComponent("AWP Макрос", false));
            this.moduleComponents.add(new ModuleComponent("QuickStairs", false));
            this.moduleComponents.add(new ModuleComponent("DigSpam", false));
            break;
         case MOVEMENT:
            this.moduleComponents.add(new ModuleComponent("FlySpeed", false));
            this.moduleComponents.add(new ModuleComponent("AutoSprint", Settings.autoSprintEnabled));
            break;
         case VISUALS:
            this.moduleComponents.add(new ModuleComponent("Nametags", Settings.nametagsEnabled));
            this.moduleComponents.add(new ModuleComponent("Health Display", Settings.healthDisplayEnabled));
            this.moduleComponents.add(new ModuleComponent("Rainbow Hitbox", Settings.rainbowHitboxEnabled));
            this.moduleComponents.add(new ModuleComponent("Hitbox Eggs", Settings.hitboxEggsEnabled));
            this.moduleComponents.add(new ModuleComponent("HitMarker", Settings.hitMarkerEnabled));
            this.moduleComponents.add(new ModuleComponent("Killstreak", Settings.showKillstreak));
            this.moduleComponents.add(new ModuleComponent("Предикт", Settings.predictEnabled));
            this.moduleComponents.add(new ModuleComponent("Свой КД", Settings.showOwnCD));
            this.moduleComponents.add(new ModuleComponent("Damage Indicators", Settings.damageIndicatorsEnabled));
            this.moduleComponents.add(new ModuleComponent("Healing Overlay", Settings.healingOverlayEnabled));
            break;
         case PLAYER:
            this.moduleComponents.add(new ModuleComponent("Скрыть таб", Settings.hideTabEnabled));
            this.moduleComponents.add(new ModuleComponent("Скрыть табло", Settings.hideScoreboardEnabled));
            this.moduleComponents.add(new ModuleComponent("Фейк ник", Settings.fakeNameEnabled));
            this.moduleComponents.add(new ModuleComponent("Фон чата", Settings.chatBackgroundEnabled));
            break;
         case OTHER:
            this.moduleComponents.add(new ModuleComponent("InventoryWalk", Settings.inventoryWalkEnabled));
            this.moduleComponents.add(new ModuleComponent("InvWalk Strict", Settings.inventoryWalkStrict));
            this.moduleComponents.add(new ModuleComponent("Freecam", Settings.freecamEnabled));
            this.moduleComponents.add(new ModuleComponent("ChestStealer", Settings.chestStealerEnabled));
            this.moduleComponents.add(new ModuleComponent("Player Alerts", Settings.playerAlertEnabled));
            this.moduleComponents.add(new ModuleComponent("FPS Counter", Settings.showFPS));
            this.moduleComponents.add(new ModuleComponent("Coordinates", Settings.showCoords));
            this.moduleComponents.add(new ModuleComponent("Speed", Settings.showSpeed));
            this.moduleComponents.add(new ModuleComponent("Ping", Settings.showPing));
      }

   }

   public void render(int mouseX, int mouseY, float partialTicks) {
      this.scrollHandler.update();
      int bgColor = (new Color(20, 20, 25, 240)).getRGB();
      RenderUtils.drawRoundedRect((int)this.x, (int)this.y, (int)(this.x + this.width), (int)(this.y + this.height), 10, bgColor);
      float titleY = this.y + 8.0F;
      Minecraft.func_71410_x().field_71466_p.func_78276_b(this.category.getName(), (int)(this.x + 11.0F), (int)titleY, (new Color(255, 255, 255, 255)).getRGB());
      float separatorY = this.y + 24.0F;
      Gui.func_73734_a((int)this.x + 10, (int)separatorY, (int)(this.x + this.width - 10.0F), (int)(separatorY + 1.0F), (new Color(255, 255, 255, 10)).getRGB());
      float moduleY = separatorY + 4.0F - (float)this.scrollHandler.getValue();

      for(ModuleComponent module : this.moduleComponents) {
         module.setX(this.x);
         module.setY(moduleY);
         module.setWidth(this.width);
         module.render(mouseX, mouseY, partialTicks);
         moduleY += module.getHeight();
      }

   }

   public void onMouseClicked(double mouseX, double mouseY, int button) {
      for(ModuleComponent module : this.moduleComponents) {
         if (module.isHovered(mouseX, mouseY)) {
            module.onMouseClicked(mouseX, mouseY, button);
         }
      }

   }

   public void onMouseReleased(double mouseX, double mouseY, int button) {
      for(ModuleComponent module : this.moduleComponents) {
         module.onMouseReleased(mouseX, mouseY, button);
      }

   }

   public void onKeyPressed(int keyCode, int scanCode, int modifiers) {
      for(ModuleComponent module : this.moduleComponents) {
         module.onKeyPressed(keyCode, scanCode, modifiers);
      }

   }

   public void onScroll(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
      if (this.isHovered(mouseX, mouseY)) {
         this.scrollHandler.scroll(verticalAmount);
      }

   }

   public boolean isHovered(double mouseX, double mouseY) {
      return mouseX >= (double)this.x && mouseX <= (double)(this.x + this.width) && mouseY >= (double)this.y && mouseY <= (double)(this.y + this.height);
   }

   public void setX(float x) {
      this.x = x;
   }

   public void setY(float y) {
      this.y = y;
   }

   public void setWidth(float width) {
      this.width = width;
   }

   public void setHeight(float height) {
      this.height = height;
   }

   public float getX() {
      return this.x;
   }

   public float getY() {
      return this.y;
   }

   public float getWidth() {
      return this.width;
   }

   public float getHeight() {
      return this.height;
   }

   public MenuCategory getCategory() {
      return this.category;
   }

   public List<ModuleComponent> getModuleComponents() {
      return this.moduleComponents;
   }
}
