package ru.mcdayz.holdclick.framework;

import java.awt.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import ru.mcdayz.holdclick.Settings;

public class ModuleComponent {
   private float x;
   private float y;
   private float width;
   private float height = 23.0F;
   private final String moduleName;
   private boolean enabled;
   private final Animation hoverAnimation = new Animation(200L);
   private final Animation enableAnimation = new Animation(300L);

   public ModuleComponent(String moduleName, boolean enabled) {
      this.moduleName = moduleName;
      this.enabled = enabled;
   }

   public void render(int mouseX, int mouseY, float partialTicks) {
      boolean hovered = this.isHovered((double)mouseX, (double)mouseY);
      this.hoverAnimation.update(hovered ? 1.0F : 0.0F);
      this.enableAnimation.update(this.enabled ? 1.0F : 0.0F);
      if (this.hoverAnimation.getValue() > 0.01F) {
         int alpha = (int)(this.hoverAnimation.getValue() * 15.0F);
         Gui.func_73734_a((int)(this.x + 3.0F), (int)(this.y + 1.5F), (int)(this.x + this.width - 3.0F), (int)(this.y + this.height - 1.5F), (new Color(255, 255, 255, alpha)).getRGB());
      }

      float textAlpha = 0.82F + 0.18F * this.enableAnimation.getValue() + 0.08F * this.hoverAnimation.getValue();
      int textColor = (new Color(255, 255, 255, (int)(textAlpha * 255.0F))).getRGB();
      int var10002 = (int)(this.x + 11.0F);
      int var10003 = (int)(this.y + 8.0F);
      Minecraft.func_71410_x().field_71466_p.func_78276_b(this.moduleName, var10002, var10003, textColor);
      if (this.enableAnimation.getValue() > 0.0F) {
         float iconX = this.x + this.width - 16.0F - this.enableAnimation.getValue() * 1.5F;
         float iconY = this.y + 7.5F;
         float iconSize = 6.0F;
         int iconAlpha = (int)(this.enableAnimation.getValue() * 255.0F);
         Gui.func_73734_a((int)iconX, (int)iconY, (int)(iconX + iconSize), (int)(iconY + iconSize), (new Color(151, 71, 255, iconAlpha)).getRGB());
      }

   }

   public void onMouseClicked(double mouseX, double mouseY, int button) {
      if (button == 0) {
         this.enabled = !this.enabled;
         this.saveToSettings();
      }

   }

   private void saveToSettings() {
      switch (this.moduleName) {
         case "HoldClick":
            Settings.holdclickEnabled = this.enabled;
            break;
         case "Nametags":
            Settings.nametagsEnabled = this.enabled;
            break;
         case "Health Display":
            Settings.healthDisplayEnabled = this.enabled;
            break;
         case "Rainbow Hitbox":
            Settings.rainbowHitboxEnabled = this.enabled;
            break;
         case "Hitbox Eggs":
            Settings.hitboxEggsEnabled = this.enabled;
            break;
         case "HitMarker":
            Settings.hitMarkerEnabled = this.enabled;
            break;
         case "Killstreak":
            Settings.showKillstreak = this.enabled;
            break;
         case "Предикт":
            Settings.predictEnabled = this.enabled;
            break;
         case "Свой КД":
            Settings.showOwnCD = this.enabled;
            break;
         case "Damage Indicators":
            Settings.damageIndicatorsEnabled = this.enabled;
            break;
         case "Healing Overlay":
            Settings.healingOverlayEnabled = this.enabled;
            break;
         case "Скрыть таб":
            Settings.hideTabEnabled = this.enabled;
            break;
         case "Скрыть табло":
            Settings.hideScoreboardEnabled = this.enabled;
            break;
         case "Фейк ник":
            Settings.fakeNameEnabled = this.enabled;
            break;
         case "Фон чата":
            Settings.chatBackgroundEnabled = this.enabled;
            break;
         case "AutoSprint":
            Settings.autoSprintEnabled = this.enabled;
            break;
         case "InventoryWalk":
            Settings.inventoryWalkEnabled = this.enabled;
            break;
         case "InvWalk Strict":
            Settings.inventoryWalkStrict = this.enabled;
            break;
         case "Freecam":
            Settings.freecamEnabled = this.enabled;
            break;
         case "ChestStealer":
            Settings.chestStealerEnabled = this.enabled;
            break;
         case "Player Alerts":
            Settings.playerAlertEnabled = this.enabled;
            break;
         case "FPS Counter":
            Settings.showFPS = this.enabled;
            break;
         case "Coordinates":
            Settings.showCoords = this.enabled;
            break;
         case "Speed":
            Settings.showSpeed = this.enabled;
            break;
         case "Ping":
            Settings.showPing = this.enabled;
      }

   }

   public void onMouseReleased(double mouseX, double mouseY, int button) {
   }

   public void onKeyPressed(int keyCode, int scanCode, int modifiers) {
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

   public float getHeight() {
      return this.height;
   }
}
