package ru.mcdayz.holdclick.gui;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.input.Mouse;
import ru.mcdayz.holdclick.Config;

public class DropDownGUI extends GuiScreen {
   private final List<Panel> panels = new ArrayList();
   private float animation = 0.0F;
   private boolean closing = false;

   public DropDownGUI() {
      this.panels.add(new Panel(Category.COMBAT));
      this.panels.add(new Panel(Category.MOVEMENT));
      this.panels.add(new Panel(Category.RENDER));
      this.panels.add(new Panel(Category.PLAYER));
      this.panels.add(new Panel(Category.MISC));
   }

   public void func_73866_w_() {
      this.animation = 0.0F;
      this.closing = false;
      super.func_73866_w_();
   }

   public void func_73863_a(int mouseX, int mouseY, float partialTicks) {
      if (!this.closing) {
         this.animation = Math.min(1.0F, this.animation + 0.05F);
      } else {
         this.animation = Math.max(0.0F, this.animation - 0.05F);
         if (this.animation <= 0.0F) {
            this.field_146297_k.func_147108_a((GuiScreen)null);
            return;
         }
      }

      ScaledResolution sr = new ScaledResolution(this.field_146297_k);
      func_73734_a(0, 0, sr.func_78326_a(), sr.func_78328_b(), (int)(this.animation * 128.0F) << 24);
      float panelWidth = 135.0F;
      float panelHeight = 350.0F;
      float spacing = 10.0F;
      float totalWidth = (float)this.panels.size() * (panelWidth + spacing) - spacing;
      float startX = ((float)sr.func_78326_a() - totalWidth) / 2.0F;
      float startY = ((float)sr.func_78328_b() - panelHeight) / 2.0F;
      GlStateManager.func_179094_E();
      GlStateManager.func_179109_b((float)sr.func_78326_a() / 2.0F, (float)sr.func_78328_b() / 2.0F, 0.0F);
      GlStateManager.func_179152_a(this.animation, this.animation, 1.0F);
      GlStateManager.func_179109_b((float)(-sr.func_78326_a()) / 2.0F, (float)(-sr.func_78328_b()) / 2.0F, 0.0F);

      for(int i = 0; i < this.panels.size(); ++i) {
         Panel panel = (Panel)this.panels.get(i);
         float panelX = startX + (float)i * (panelWidth + spacing);
         panel.render(panelX, startY, panelWidth, panelHeight, mouseX, mouseY);
      }

      GlStateManager.func_179121_F();
      super.func_73863_a(mouseX, mouseY, partialTicks);
   }

   protected void func_73864_a(int mouseX, int mouseY, int mouseButton) throws IOException {
      ScaledResolution sr = new ScaledResolution(this.field_146297_k);
      float panelWidth = 135.0F;
      float panelHeight = 350.0F;
      float spacing = 10.0F;
      float totalWidth = (float)this.panels.size() * (panelWidth + spacing) - spacing;
      float startX = ((float)sr.func_78326_a() - totalWidth) / 2.0F;
      float startY = ((float)sr.func_78328_b() - panelHeight) / 2.0F;

      for(int i = 0; i < this.panels.size(); ++i) {
         Panel panel = (Panel)this.panels.get(i);
         float panelX = startX + (float)i * (panelWidth + spacing);
         panel.mouseClick(panelX, startY, panelWidth, panelHeight, mouseX, mouseY, mouseButton);
      }

      super.func_73864_a(mouseX, mouseY, mouseButton);
   }

   protected void func_146286_b(int mouseX, int mouseY, int state) {
      for(Panel panel : this.panels) {
         panel.mouseRelease((float)mouseX, (float)mouseY, state);
      }

      super.func_146286_b(mouseX, mouseY, state);
   }

   public void func_146274_d() throws IOException {
      super.func_146274_d();
      int wheel = Mouse.getEventDWheel();
      if (wheel != 0) {
         int mouseX = Mouse.getEventX() * this.field_146294_l / this.field_146297_k.field_71443_c;
         int mouseY = this.field_146295_m - Mouse.getEventY() * this.field_146295_m / this.field_146297_k.field_71440_d - 1;
         ScaledResolution sr = new ScaledResolution(this.field_146297_k);
         float panelWidth = 135.0F;
         float panelHeight = 350.0F;
         float spacing = 10.0F;
         float totalWidth = (float)this.panels.size() * (panelWidth + spacing) - spacing;
         float startX = ((float)sr.func_78326_a() - totalWidth) / 2.0F;
         float startY = ((float)sr.func_78328_b() - panelHeight) / 2.0F;

         for(int i = 0; i < this.panels.size(); ++i) {
            Panel panel = (Panel)this.panels.get(i);
            float panelX = startX + (float)i * (panelWidth + spacing);
            if ((float)mouseX >= panelX && (float)mouseX <= panelX + panelWidth && (float)mouseY >= startY && (float)mouseY <= startY + panelHeight) {
               panel.scroll(wheel > 0 ? 20.0F : -20.0F);
            }
         }
      }

   }

   protected void func_73869_a(char typedChar, int keyCode) throws IOException {
      if (keyCode == 1) {
         this.closing = true;
      }

      for(Panel panel : this.panels) {
         panel.keyPressed(keyCode, 0, 0);
         panel.charTyped(typedChar, 0);
      }

      super.func_73869_a(typedChar, keyCode);
   }

   public boolean func_73868_f() {
      return false;
   }

   public void func_146281_b() {
      Config.save();
      super.func_146281_b();
   }
}
