package ru.mcdayz.holdclick.gui;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import org.lwjgl.opengl.GL11;
import ru.mcdayz.holdclick.gui.components.ModuleComponent;
import ru.mcdayz.holdclick.gui.impl.Component;

public class Panel {
   private final Category category;
   private final List<ModuleComponent> modules;
   private float scroll;
   private float animatedScroll;
   private float max;

   public Panel(Category category) {
      this.modules = new ArrayList();
      this.scroll = 0.0F;
      this.animatedScroll = 0.0F;
      this.max = 0.0F;
      this.category = category;
      this.loadModules();
   }

   public Panel(String categoryName) {
      this(Category.valueOf(categoryName));
   }

   private void loadModules() {
      for(Module module : ModuleRegistry.getModulesByCategory(this.category)) {
         ModuleComponent component = new ModuleComponent(module);
         component.setPanel(this);
         this.modules.add(component);
      }

   }

   public void render(float x, float y, float width, float height, int mouseX, int mouseY) {
      this.animatedScroll = MathUtil.fast(this.animatedScroll, this.scroll, 10.0F);
      float headerHeight = 25.0F;
      DisplayUtils.drawRoundedRect(x, y, width, height, 8.0F, ColorUtils.rgba(12, 12, 18, 220));
      Minecraft.func_71410_x().field_71466_p.func_175063_a(this.category.getName(), (float)((int)(x + width / 2.0F - (float)(Minecraft.func_71410_x().field_71466_p.func_78256_a(this.category.getName()) / 2))), (float)((int)(y + headerHeight / 2.0F - 4.0F)), -1);
      Gui.func_73734_a((int)(x + 10.0F), (int)(y + headerHeight), (int)(x + width - 10.0F), (int)(y + headerHeight + 1.0F), ColorUtils.rgba(255, 255, 255, 10));
      this.enableScissor((int)x, (int)(y + headerHeight + 5.0F), (int)width, (int)(height - headerHeight - 10.0F));
      this.drawComponents(x, y + headerHeight + 5.0F, width, height - headerHeight - 10.0F, mouseX, mouseY);
      this.disableScissor();
   }

   private void drawComponents(float x, float y, float width, float height, int mouseX, int mouseY) {
      float offset = 0.0F;
      if (this.max > height - 10.0F) {
         this.scroll = Math.max(-this.max + height - 10.0F, Math.min(0.0F, this.scroll));
      } else {
         this.scroll = 0.0F;
      }

      for(ModuleComponent component : this.modules) {
         component.setX(x + 5.0F);
         component.setY(y + offset + 5.0F + this.animatedScroll);
         component.setWidth(width - 10.0F);
         component.setHeight(18.0F);
         component.animation.update();
         if (component.animation.getValue() > (double)0.0F) {
            float componentOffset = 0.0F;

            for(Component subComponent : component.getComponents()) {
               if (subComponent.isVisible()) {
                  componentOffset += subComponent.getHeight();
               }
            }

            componentOffset = (float)((double)componentOffset * component.animation.getValue());
            component.setHeight(component.getHeight() + componentOffset);
         }

         component.render((float)mouseX, (float)mouseY);
         offset += component.getHeight() + 2.0F;
      }

      this.max = offset;
   }

   public void mouseClick(float panelX, float panelY, float width, float height, int mouseX, int mouseY, int button) {
      for(ModuleComponent component : this.modules) {
         component.mouseClick((float)mouseX, (float)mouseY, button);
      }

   }

   public void mouseRelease(float mouseX, float mouseY, int button) {
      for(ModuleComponent component : this.modules) {
         component.mouseRelease(mouseX, mouseY, button);
      }

   }

   public void keyPressed(int key, int scanCode, int modifiers) {
      for(ModuleComponent component : this.modules) {
         component.keyPressed(key, scanCode, modifiers);
      }

   }

   public void charTyped(char codePoint, int modifiers) {
      for(ModuleComponent component : this.modules) {
         component.charTyped(codePoint, modifiers);
      }

   }

   public void scroll(float amount) {
      float maxScroll = Math.max(0.0F, this.max - 300.0F);
      this.scroll = Math.max(-maxScroll, Math.min(0.0F, this.scroll + amount));
   }

   private void enableScissor(int x, int y, int width, int height) {
      GL11.glEnable(3089);
      ScaledResolution sr = new ScaledResolution(Minecraft.func_71410_x());
      int scale = sr.func_78325_e();
      GL11.glScissor(x * scale, Minecraft.func_71410_x().field_71440_d - (y + height) * scale, width * scale, height * scale);
   }

   private void disableScissor() {
      GL11.glDisable(3089);
   }
}
