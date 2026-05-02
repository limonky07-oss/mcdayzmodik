package ru.mcdayz.holdclick.gui.components;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import org.lwjgl.input.Keyboard;
import ru.mcdayz.holdclick.gui.Animation;
import ru.mcdayz.holdclick.gui.BooleanSetting;
import ru.mcdayz.holdclick.gui.ButtonSetting;
import ru.mcdayz.holdclick.gui.ColorUtils;
import ru.mcdayz.holdclick.gui.DisplayUtils;
import ru.mcdayz.holdclick.gui.Module;
import ru.mcdayz.holdclick.gui.Setting;
import ru.mcdayz.holdclick.gui.SliderSetting;
import ru.mcdayz.holdclick.gui.impl.Component;

public class ModuleComponent extends Component {
   private final Module module;
   public Animation animation = new Animation();
   public boolean open;
   private boolean bind;
   private final List<Component> components = new ArrayList();

   public ModuleComponent(Module module) {
      this.module = module;

      for(Setting<?> setting : module.getSettings()) {
         if (setting instanceof BooleanSetting) {
            this.components.add(new BooleanComponent((BooleanSetting)setting));
         } else if (setting instanceof SliderSetting) {
            this.components.add(new SliderComponent((SliderSetting)setting));
         } else if (setting instanceof ButtonSetting) {
            this.components.add(new ButtonComponent((ButtonSetting)setting));
         }
      }

      this.animation.setValue((double)0.0F);
      this.animation.animate((double)0.0F, 0.3);
   }

   public void render(float mouseX, float mouseY) {
      this.module.getAnimation().update();
      this.animation.update();
      boolean hovered = this.isHovered(mouseX, mouseY, 18.0F);
      if (hovered) {
         DisplayUtils.drawRoundedRect(this.getX(), this.getY(), this.getWidth(), 18.0F, 4.0F, ColorUtils.rgba(255, 255, 255, 10));
      }

      this.drawText();
      if (this.animation.getValue() > 0.01) {
         this.drawComponents(mouseX, mouseY);
      }

   }

   private void drawText() {
      int textColor = this.module.isEnabled() ? -1 : ColorUtils.rgb(160, 160, 170);
      Minecraft.func_71410_x().field_71466_p.func_175063_a(this.module.getName(), (float)((int)(this.getX() + 5.0F)), (float)((int)(this.getY() + 6.0F)), textColor);
      if (!this.components.isEmpty()) {
         String rightText = this.bind ? (this.module.getBind() == 0 ? "..." : Keyboard.getKeyName(this.module.getBind())) : "...";
         int textWidth = Minecraft.func_71410_x().field_71466_p.func_78256_a(rightText);
         Minecraft.func_71410_x().field_71466_p.func_175063_a(rightText, (float)((int)(this.getX() + this.getWidth() - (float)textWidth - 5.0F)), (float)((int)(this.getY() + 6.0F)), ColorUtils.rgba(160, 160, 170, 255));
      }

   }

   public void drawComponents(float mouseX, float mouseY) {
      float settingsHeight = 0.0F;

      for(Component component : this.components) {
         if (component.isVisible()) {
            settingsHeight += component.getHeight();
         }
      }

      settingsHeight = (float)((double)settingsHeight * this.animation.getValue());
      if (settingsHeight > 0.5F) {
         DisplayUtils.drawRoundedRect(this.getX(), this.getY() + 18.0F, this.getWidth(), settingsHeight, 4.0F, ColorUtils.rgba(10, 10, 15, 150));
         float y = this.getY() + 18.0F;

         for(Component component : this.components) {
            if (component.isVisible()) {
               component.setX(this.getX() + 3.0F);
               component.setY(y);
               component.setWidth(this.getWidth() - 6.0F);
               component.render(mouseX, mouseY);
               y = (float)((double)y + (double)component.getHeight() * this.animation.getValue());
            }
         }
      }

   }

   public void mouseClick(float mouseX, float mouseY, int button) {
      if (this.isHovered(mouseX, mouseY, 18.0F)) {
         if (button == 0) {
            this.module.toggle();
         }

         if (button == 1) {
            this.open = !this.open;
            this.animation.animate(this.open ? (double)1.0F : (double)0.0F, 0.2);
         }

         if (button == 2) {
            this.bind = !this.bind;
         }
      }

      if (this.isHovered(mouseX, mouseY) && this.open) {
         for(Component component : this.components) {
            if (component.isVisible()) {
               component.mouseClick(mouseX, mouseY, button);
            }
         }
      }

   }

   public void mouseRelease(float mouseX, float mouseY, int mouse) {
      for(Component component : this.components) {
         component.mouseRelease(mouseX, mouseY, mouse);
      }

   }

   public void charTyped(char codePoint, int modifiers) {
      for(Component component : this.components) {
         if (component.isVisible()) {
            component.charTyped(codePoint, modifiers);
         }
      }

   }

   public void keyPressed(int key, int scanCode, int modifiers) {
      for(Component component : this.components) {
         if (component.isVisible()) {
            component.keyPressed(key, scanCode, modifiers);
         }
      }

      if (this.bind) {
         if (key == 211) {
            this.module.setBind(0);
         } else {
            this.module.setBind(key);
         }

         this.bind = false;
      }

   }

   public List<Component> getComponents() {
      return this.components;
   }
}
