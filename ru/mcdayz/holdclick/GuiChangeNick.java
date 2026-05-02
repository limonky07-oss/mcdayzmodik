package ru.mcdayz.holdclick;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;

public class GuiChangeNick extends GuiScreen {
   private GuiScreen parent;
   private GuiTextField nameField;
   private float animProgress = 0.0F;
   private static final ColorButton[] COLOR_PALETTE = new ColorButton[]{new ColorButton('0', "Черный", -16777216), new ColorButton('1', "Темно-синий", -16777046), new ColorButton('2', "Темно-зеленый", -16733696), new ColorButton('3', "Темно-голубой", -16733526), new ColorButton('4', "Темно-красный", -5636096), new ColorButton('5', "Темно-фиолетовый", -5635926), new ColorButton('6', "Золотой", -22016), new ColorButton('7', "Серый", -5592406), new ColorButton('8', "Темно-серый", -11184811), new ColorButton('9', "Синий", -11184641), new ColorButton('a', "Зеленый", -11141291), new ColorButton('b', "Голубой", -11141121), new ColorButton('c', "Красный", -43691), new ColorButton('d', "Розовый", -43521), new ColorButton('e', "Желтый", -171), new ColorButton('f', "Белый", -1)};
   private List<ColorButtonRect> colorButtons = new ArrayList();

   public GuiChangeNick(GuiScreen parent) {
      this.parent = parent;
   }

   public void func_73866_w_() {
      this.field_146292_n.clear();
      this.colorButtons.clear();
      this.animProgress = 0.0F;
      ScaledResolution sr = new ScaledResolution(this.field_146297_k);
      int centerX = sr.func_78326_a() / 2;
      int centerY = sr.func_78328_b() / 2;
      this.nameField = new GuiTextField(0, this.field_146289_q, centerX - 100, centerY - 5, 200, 20);
      this.nameField.func_146203_f(32);
      this.nameField.func_146180_a(Settings.fakeName);
      this.nameField.func_146195_b(true);
      this.field_146292_n.add(new GuiButton(1, centerX - 105, centerY + 85, 100, 20, "Сохранить"));
      this.field_146292_n.add(new GuiButton(2, centerX + 5, centerY + 85, 100, 20, "Отмена"));
      int paletteStartY = centerY + 20;
      int buttonSize = 20;
      int spacing = 4;
      int colorsPerRow = 8;

      for(int i = 0; i < COLOR_PALETTE.length; ++i) {
         int row = i / colorsPerRow;
         int col = i % colorsPerRow;
         int x = centerX - colorsPerRow * (buttonSize + spacing) / 2 + col * (buttonSize + spacing);
         int y = paletteStartY + row * (buttonSize + spacing);
         this.colorButtons.add(new ColorButtonRect(x, y, buttonSize, buttonSize, COLOR_PALETTE[i]));
      }

   }

   public void func_73863_a(int mouseX, int mouseY, float partialTicks) {
      this.func_146276_q_();
      this.animProgress = Math.min(1.0F, this.animProgress + 0.15F);
      ScaledResolution sr = new ScaledResolution(this.field_146297_k);
      int centerX = sr.func_78326_a() / 2;
      int centerY = sr.func_78328_b() / 2;
      int boxW = 300;
      int boxH = 220;
      int x = centerX - boxW / 2;
      int y = centerY - boxH / 2;
      GlStateManager.func_179094_E();
      float scale = 0.8F + this.animProgress * 0.2F;
      GlStateManager.func_179109_b((float)centerX * (1.0F - scale), (float)centerY * (1.0F - scale), 0.0F);
      GlStateManager.func_179152_a(scale, scale, 1.0F);
      func_73734_a(x, y, x + boxW, y + boxH, -14935012);
      func_73734_a(x, y, x + boxW, y + 2, -3407872);
      func_73734_a(x, y + boxH - 2, x + boxW, y + boxH, -3407872);
      func_73734_a(x, y, x + 2, y + boxH, -3407872);
      func_73734_a(x + boxW - 2, y, x + boxW, y + boxH, -3407872);
      String title = "ИЗМЕНИТЬ НИК";
      int titleW = this.field_146289_q.func_78256_a(title);
      this.field_146289_q.func_175063_a(title, (float)(x + boxW / 2 - titleW / 2), (float)(y + 10), -65536);
      func_73734_a(x + 10, y + 25, x + boxW - 10, y + 26, -13421773);
      String hint = "Введите новый ник (используйте & для цветов)";
      int hintW = this.field_146289_q.func_78256_a(hint);
      this.field_146289_q.func_175063_a(hint, (float)(x + boxW / 2 - hintW / 2), (float)(y + 35), -7829368);
      String colorHint = "Или выберите цвет из палитры:";
      int colorHintW = this.field_146289_q.func_78256_a(colorHint);
      this.field_146289_q.func_175063_a(colorHint, (float)(x + boxW / 2 - colorHintW / 2), (float)(y + 45), -10066330);
      func_73734_a(centerX - 105, centerY - 10, centerX + 105, centerY + 15, -15790321);
      func_73734_a(centerX - 105, centerY - 10, centerX + 105, centerY - 9, -12303292);
      func_73734_a(centerX - 105, centerY + 14, centerX + 105, centerY + 15, -12303292);
      this.nameField.func_146194_f();

      for(ColorButtonRect btn : this.colorButtons) {
         boolean hovered = btn.isHovered(mouseX, mouseY);
         int bgColor = hovered ? -13421773 : -15066598;
         func_73734_a(btn.x, btn.y, btn.x + btn.width, btn.y + btn.height, bgColor);
         int padding = 3;
         func_73734_a(btn.x + padding, btn.y + padding, btn.x + btn.width - padding, btn.y + btn.height - padding, btn.color.color);
         int borderColor = hovered ? -1 : -11184811;
         func_73734_a(btn.x, btn.y, btn.x + btn.width, btn.y + 1, borderColor);
         func_73734_a(btn.x, btn.y + btn.height - 1, btn.x + btn.width, btn.y + btn.height, borderColor);
         func_73734_a(btn.x, btn.y, btn.x + 1, btn.y + btn.height, borderColor);
         func_73734_a(btn.x + btn.width - 1, btn.y, btn.x + btn.width, btn.y + btn.height, borderColor);
      }

      if (!this.nameField.func_146179_b().trim().isEmpty()) {
         String rawText = this.nameField.func_146179_b();
         String coloredText = rawText.replace('&', '§');
         String preview = "Превью: " + coloredText;
         int previewW = this.field_146289_q.func_78256_a(preview);
         this.field_146289_q.func_78276_b(preview, x + boxW / 2 - previewW / 2, y + boxH - 25, -1);
      }

      for(ColorButtonRect btn : this.colorButtons) {
         if (btn.isHovered(mouseX, mouseY)) {
            String tooltip = btn.color.name + " (&" + btn.color.code + ")";
            int tooltipW = this.field_146289_q.func_78256_a(tooltip);
            int tooltipX = mouseX + 10;
            int tooltipY = mouseY - 10;
            func_73734_a(tooltipX - 2, tooltipY - 2, tooltipX + tooltipW + 2, tooltipY + 10, -536870912);
            this.field_146289_q.func_175063_a(tooltip, (float)tooltipX, (float)tooltipY, -1);
            break;
         }
      }

      GlStateManager.func_179121_F();
      super.func_73863_a(mouseX, mouseY, partialTicks);
   }

   protected void func_146284_a(GuiButton button) throws IOException {
      if (button.field_146127_k == 1) {
         String newName = this.nameField.func_146179_b().trim();
         if (!newName.isEmpty()) {
            Settings.fakeName = newName.replace('&', '§');
            Config.save();
         }

         this.field_146297_k.func_147108_a(this.parent);
      } else if (button.field_146127_k == 2) {
         this.field_146297_k.func_147108_a(this.parent);
      }

   }

   protected void func_73869_a(char typedChar, int keyCode) throws IOException {
      if (!this.nameField.func_146201_a(typedChar, keyCode)) {
         if (keyCode == 28) {
            String newName = this.nameField.func_146179_b().trim();
            if (!newName.isEmpty()) {
               Settings.fakeName = newName.replace('&', '§');
               Config.save();
            }

            this.field_146297_k.func_147108_a(this.parent);
         } else if (keyCode == 1) {
            this.field_146297_k.func_147108_a(this.parent);
         } else {
            super.func_73869_a(typedChar, keyCode);
         }
      }
   }

   protected void func_73864_a(int mouseX, int mouseY, int mouseButton) throws IOException {
      if (mouseButton == 0) {
         for(ColorButtonRect btn : this.colorButtons) {
            if (btn.isHovered(mouseX, mouseY)) {
               String currentText = this.nameField.func_146179_b();
               int cursorPos = this.nameField.func_146198_h();
               String colorCode = "&" + btn.color.code;
               String newText = currentText.substring(0, cursorPos) + colorCode + currentText.substring(cursorPos);
               this.nameField.func_146180_a(newText);
               this.nameField.func_146190_e(cursorPos + 2);
               return;
            }
         }
      }

      this.nameField.func_146192_a(mouseX, mouseY, mouseButton);
      super.func_73864_a(mouseX, mouseY, mouseButton);
   }

   public void func_73876_c() {
      this.nameField.func_146178_a();
   }

   public boolean func_73868_f() {
      return false;
   }

   private static class ColorButton {
      char code;
      String name;
      int color;

      ColorButton(char code, String name, int color) {
         this.code = code;
         this.name = name;
         this.color = color;
      }
   }

   private static class ColorButtonRect {
      int x;
      int y;
      int width;
      int height;
      ColorButton color;

      ColorButtonRect(int x, int y, int width, int height, ColorButton color) {
         this.x = x;
         this.y = y;
         this.width = width;
         this.height = height;
         this.color = color;
      }

      boolean isHovered(int mouseX, int mouseY) {
         return mouseX >= this.x && mouseX <= this.x + this.width && mouseY >= this.y && mouseY <= this.y + this.height;
      }
   }
}
