package ru.mcdayz.holdclick.framework;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import org.lwjgl.input.Mouse;

public class DropDownScreen extends GuiScreen {
   private final Animation menuAnimation = new Animation(500L);
   private boolean closing = false;
   private List<MenuPanel> panels = new ArrayList();
   private float panelWidth = 140.0F;
   private float panelHeight = 290.0F;

   public void func_73866_w_() {
      this.closing = false;
      this.panels.clear();

      for(MenuCategory category : MenuCategory.values()) {
         MenuPanel panel = new MenuPanel(category);
         panel.setWidth(this.panelWidth);
         panel.setHeight(this.panelHeight);
         panel.onInit();
         this.panels.add(panel);
      }

      super.func_73866_w_();
   }

   public void func_73863_a(int mouseX, int mouseY, float partialTicks) {
      this.menuAnimation.update(this.closing ? 0.0F : 1.0F);
      ScaledResolution sr = new ScaledResolution(this.field_146297_k);
      float spacing = 10.0F;
      float totalWidth = (this.panelWidth + spacing) * (float)this.panels.size() - spacing;
      float x = ((float)sr.func_78326_a() - totalWidth) / 2.0F;
      float y = ((float)sr.func_78328_b() - this.panelHeight) / 2.0F;
      float offset = 0.0F;

      for(MenuPanel panel : this.panels) {
         panel.setX(x + offset);
         panel.setY(y);
         panel.setWidth(this.panelWidth);
         panel.setHeight(this.panelHeight);
         offset += this.panelWidth + spacing;
      }

      for(MenuPanel panel : this.panels) {
         panel.render(mouseX, mouseY, partialTicks);
      }

   }

   public void func_73864_a(int mouseX, int mouseY, int mouseButton) throws IOException {
      for(MenuPanel panel : this.panels) {
         if (panel.isHovered((double)mouseX, (double)mouseY)) {
            panel.onMouseClicked((double)mouseX, (double)mouseY, mouseButton);
         }
      }

      super.func_73864_a(mouseX, mouseY, mouseButton);
   }

   public void func_146286_b(int mouseX, int mouseY, int state) {
      for(MenuPanel panel : this.panels) {
         panel.onMouseReleased((double)mouseX, (double)mouseY, state);
      }

      super.func_146286_b(mouseX, mouseY, state);
   }

   public void func_73869_a(char typedChar, int keyCode) throws IOException {
      if (keyCode == 1) {
         this.closing = true;
         this.field_146297_k.func_147108_a((GuiScreen)null);
      }

      for(MenuPanel panel : this.panels) {
         panel.onKeyPressed(keyCode, 0, 0);
      }

      super.func_73869_a(typedChar, keyCode);
   }

   public void func_146274_d() throws IOException {
      super.func_146274_d();
      int mouseX = Mouse.getEventX() * this.field_146294_l / this.field_146297_k.field_71443_c;
      int mouseY = this.field_146295_m - Mouse.getEventY() * this.field_146295_m / this.field_146297_k.field_71440_d - 1;
      int wheel = Mouse.getEventDWheel();
      if (wheel != 0) {
         for(MenuPanel panel : this.panels) {
            if (panel.isHovered((double)mouseX, (double)mouseY)) {
               panel.onScroll((double)mouseX, (double)mouseY, (double)0.0F, wheel > 0 ? (double)1.0F : (double)-1.0F);
            }
         }
      }

   }

   public boolean func_73868_f() {
      return false;
   }
}
