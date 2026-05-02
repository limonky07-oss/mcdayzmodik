package ru.mcdayz.holdclick;

import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.input.Mouse;

public class GuiMacroTimings extends GuiScreen {
   private GuiScreen parent;
   private float animProgress = 0.0F;
   private GuiTextField awpForceSlot0Field;
   private GuiTextField awpScopeField;
   private GuiTextField awpShootField;
   private GuiTextField awpForceSlot2Field;
   private GuiTextField awpMaxAttemptsField;
   private GuiTextField awpMinDelayField;
   private GuiTextField qsSwapWaitField;
   private GuiTextField qsPreUseField;
   private GuiTextField qsUseField;
   private GuiTextField qsPostUseField;
   private GuiTextField qsSwapBackField;
   private GuiTextField qsMaxAttemptsField;
   private int scrollOffset = 0;
   private static final int MAX_SCROLL = 100;

   public GuiMacroTimings(GuiScreen parent) {
      this.parent = parent;
   }

   public void func_73866_w_() {
      this.field_146292_n.clear();
      this.animProgress = 0.0F;
      ScaledResolution sr = new ScaledResolution(this.field_146297_k);
      int centerX = sr.func_78326_a() / 2;
      int centerY = sr.func_78328_b() / 2;
      int fieldX = centerX - 80;
      int baseY = centerY - 140 + this.scrollOffset;
      this.awpForceSlot0Field = this.createField(0, fieldX, baseY + 40, String.valueOf(Settings.awpForceSlot0Ticks));
      this.awpScopeField = this.createField(1, fieldX, baseY + 65, String.valueOf(Settings.awpScopeTicks));
      this.awpShootField = this.createField(2, fieldX, baseY + 90, String.valueOf(Settings.awpShootTicks));
      this.awpForceSlot2Field = this.createField(3, fieldX, baseY + 115, String.valueOf(Settings.awpForceSlot2Ticks));
      this.awpMaxAttemptsField = this.createField(4, fieldX, baseY + 140, String.valueOf(Settings.awpMaxForceAttempts));
      this.awpMinDelayField = this.createField(5, fieldX, baseY + 165, String.valueOf(Settings.awpMinActivationDelayMs));
      this.qsSwapWaitField = this.createField(6, fieldX, baseY + 210, String.valueOf(Settings.quickStairsSwapWaitTicks));
      this.qsPreUseField = this.createField(7, fieldX, baseY + 235, String.valueOf(Settings.quickStairsPreUseTicks));
      this.qsUseField = this.createField(8, fieldX, baseY + 260, String.valueOf(Settings.quickStairsUseTicks));
      this.qsPostUseField = this.createField(9, fieldX, baseY + 285, String.valueOf(Settings.quickStairsPostUseTicks));
      this.qsSwapBackField = this.createField(10, fieldX, baseY + 310, String.valueOf(Settings.quickStairsSwapBackTicks));
      this.qsMaxAttemptsField = this.createField(11, fieldX, baseY + 335, String.valueOf(Settings.quickStairsSwapBackMaxAttempts));
      this.field_146292_n.add(new GuiButton(1, centerX - 105, centerY + 140, 100, 20, "Сохранить"));
      this.field_146292_n.add(new GuiButton(2, centerX + 5, centerY + 140, 100, 20, "Отмена"));
      this.field_146292_n.add(new GuiButton(3, centerX - 50, centerY + 165, 100, 20, "Сброс"));
   }

   private GuiTextField createField(int id, int x, int y, String text) {
      GuiTextField field = new GuiTextField(id, this.field_146289_q, x, y, 160, 18);
      field.func_146203_f(10);
      field.func_146180_a(text);
      return field;
   }

   public void func_73863_a(int mouseX, int mouseY, float partialTicks) {
      this.func_146276_q_();
      this.animProgress = Math.min(1.0F, this.animProgress + 0.15F);
      ScaledResolution sr = new ScaledResolution(this.field_146297_k);
      int centerX = sr.func_78326_a() / 2;
      int centerY = sr.func_78328_b() / 2;
      int boxW = 400;
      int boxH = 340;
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
      String title = "НАСТРОЙКА ТАЙМИНГОВ МАКРОСОВ";
      int titleW = this.field_146289_q.func_78256_a(title);
      this.field_146289_q.func_175063_a(title, (float)(x + boxW / 2 - titleW / 2), (float)(y + 10), -65536);
      func_73734_a(x + 10, y + 25, x + boxW - 10, y + 26, -13421773);
      int baseY = y + 35 + this.scrollOffset;
      int labelX = x + 20;
      this.field_146289_q.func_175063_a("AWP МАКРОС", (float)labelX, (float)baseY, -22016);
      this.field_146289_q.func_78276_b("Переключение на AWP (тики):", labelX, baseY + 15, -5592406);
      this.field_146289_q.func_78276_b("Прицеливание (тики):", labelX, baseY + 40, -5592406);
      this.field_146289_q.func_78276_b("Выстрел (тики):", labelX, baseY + 65, -5592406);
      this.field_146289_q.func_78276_b("Возврат слота (тики):", labelX, baseY + 90, -5592406);
      this.field_146289_q.func_78276_b("Макс. попыток:", labelX, baseY + 115, -5592406);
      this.field_146289_q.func_78276_b("Мин. задержка (мс):", labelX, baseY + 140, -5592406);
      this.field_146289_q.func_175063_a("QUICKSTAIRS", (float)labelX, (float)(baseY + 175), -22016);
      this.field_146289_q.func_78276_b("Ожидание смены (тики):", labelX, baseY + 190, -5592406);
      this.field_146289_q.func_78276_b("Пауза перед (тики):", labelX, baseY + 215, -5592406);
      this.field_146289_q.func_78276_b("Использование (тики):", labelX, baseY + 240, -5592406);
      this.field_146289_q.func_78276_b("Пауза после (тики):", labelX, baseY + 265, -5592406);
      this.field_146289_q.func_78276_b("Возврат (тики):", labelX, baseY + 290, -5592406);
      this.field_146289_q.func_78276_b("Макс. попыток возврата:", labelX, baseY + 315, -5592406);
      this.awpForceSlot0Field.func_146194_f();
      this.awpScopeField.func_146194_f();
      this.awpShootField.func_146194_f();
      this.awpForceSlot2Field.func_146194_f();
      this.awpMaxAttemptsField.func_146194_f();
      this.awpMinDelayField.func_146194_f();
      this.qsSwapWaitField.func_146194_f();
      this.qsPreUseField.func_146194_f();
      this.qsUseField.func_146194_f();
      this.qsPostUseField.func_146194_f();
      this.qsSwapBackField.func_146194_f();
      this.qsMaxAttemptsField.func_146194_f();
      String hint = "1 тик = 50мс | Меньше значения = быстрее, но выше риск кика";
      int hintW = this.field_146289_q.func_78256_a(hint);
      this.field_146289_q.func_78276_b(hint, x + boxW / 2 - hintW / 2, y + boxH - 60, -10066330);
      GlStateManager.func_179121_F();
      super.func_73863_a(mouseX, mouseY, partialTicks);
   }

   protected void func_146284_a(GuiButton button) throws IOException {
      if (button.field_146127_k == 1) {
         try {
            Settings.awpForceSlot0Ticks = this.parseInt(this.awpForceSlot0Field.func_146179_b(), 1);
            Settings.awpScopeTicks = this.parseInt(this.awpScopeField.func_146179_b(), 1);
            Settings.awpShootTicks = this.parseInt(this.awpShootField.func_146179_b(), 1);
            Settings.awpForceSlot2Ticks = this.parseInt(this.awpForceSlot2Field.func_146179_b(), 1);
            Settings.awpMaxForceAttempts = this.parseInt(this.awpMaxAttemptsField.func_146179_b(), 25);
            Settings.awpMinActivationDelayMs = this.parseLong(this.awpMinDelayField.func_146179_b(), 500L);
            Settings.quickStairsSwapWaitTicks = this.parseInt(this.qsSwapWaitField.func_146179_b(), 2);
            Settings.quickStairsPreUseTicks = this.parseInt(this.qsPreUseField.func_146179_b(), 1);
            Settings.quickStairsUseTicks = this.parseInt(this.qsUseField.func_146179_b(), 2);
            Settings.quickStairsPostUseTicks = this.parseInt(this.qsPostUseField.func_146179_b(), 1);
            Settings.quickStairsSwapBackTicks = this.parseInt(this.qsSwapBackField.func_146179_b(), 2);
            Settings.quickStairsSwapBackMaxAttempts = this.parseInt(this.qsMaxAttemptsField.func_146179_b(), 10);
            Config.save();
         } catch (Exception e) {
            e.printStackTrace();
         }

         this.field_146297_k.func_147108_a(this.parent);
      } else if (button.field_146127_k == 2) {
         this.field_146297_k.func_147108_a(this.parent);
      } else if (button.field_146127_k == 3) {
         Settings.awpForceSlot0Ticks = 1;
         Settings.awpScopeTicks = 1;
         Settings.awpShootTicks = 1;
         Settings.awpForceSlot2Ticks = 1;
         Settings.awpMaxForceAttempts = 25;
         Settings.awpMinActivationDelayMs = 500L;
         Settings.quickStairsSwapWaitTicks = 2;
         Settings.quickStairsPreUseTicks = 1;
         Settings.quickStairsUseTicks = 2;
         Settings.quickStairsPostUseTicks = 1;
         Settings.quickStairsSwapBackTicks = 2;
         Settings.quickStairsSwapBackMaxAttempts = 10;
         Config.save();
         this.field_146297_k.func_147108_a(new GuiMacroTimings(this.parent));
      }

   }

   private int parseInt(String text, int defaultValue) {
      try {
         int value = Integer.parseInt(text.trim());
         return Math.max(1, value);
      } catch (Exception var4) {
         return defaultValue;
      }
   }

   private long parseLong(String text, long defaultValue) {
      try {
         long value = Long.parseLong(text.trim());
         return Math.max(0L, value);
      } catch (Exception var6) {
         return defaultValue;
      }
   }

   protected void func_73869_a(char typedChar, int keyCode) throws IOException {
      if (!this.awpForceSlot0Field.func_146201_a(typedChar, keyCode)) {
         if (!this.awpScopeField.func_146201_a(typedChar, keyCode)) {
            if (!this.awpShootField.func_146201_a(typedChar, keyCode)) {
               if (!this.awpForceSlot2Field.func_146201_a(typedChar, keyCode)) {
                  if (!this.awpMaxAttemptsField.func_146201_a(typedChar, keyCode)) {
                     if (!this.awpMinDelayField.func_146201_a(typedChar, keyCode)) {
                        if (!this.qsSwapWaitField.func_146201_a(typedChar, keyCode)) {
                           if (!this.qsPreUseField.func_146201_a(typedChar, keyCode)) {
                              if (!this.qsUseField.func_146201_a(typedChar, keyCode)) {
                                 if (!this.qsPostUseField.func_146201_a(typedChar, keyCode)) {
                                    if (!this.qsSwapBackField.func_146201_a(typedChar, keyCode)) {
                                       if (!this.qsMaxAttemptsField.func_146201_a(typedChar, keyCode)) {
                                          if (keyCode == 1) {
                                             this.field_146297_k.func_147108_a(this.parent);
                                          } else {
                                             super.func_73869_a(typedChar, keyCode);
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   protected void func_73864_a(int mouseX, int mouseY, int mouseButton) throws IOException {
      this.awpForceSlot0Field.func_146192_a(mouseX, mouseY, mouseButton);
      this.awpScopeField.func_146192_a(mouseX, mouseY, mouseButton);
      this.awpShootField.func_146192_a(mouseX, mouseY, mouseButton);
      this.awpForceSlot2Field.func_146192_a(mouseX, mouseY, mouseButton);
      this.awpMaxAttemptsField.func_146192_a(mouseX, mouseY, mouseButton);
      this.awpMinDelayField.func_146192_a(mouseX, mouseY, mouseButton);
      this.qsSwapWaitField.func_146192_a(mouseX, mouseY, mouseButton);
      this.qsPreUseField.func_146192_a(mouseX, mouseY, mouseButton);
      this.qsUseField.func_146192_a(mouseX, mouseY, mouseButton);
      this.qsPostUseField.func_146192_a(mouseX, mouseY, mouseButton);
      this.qsSwapBackField.func_146192_a(mouseX, mouseY, mouseButton);
      this.qsMaxAttemptsField.func_146192_a(mouseX, mouseY, mouseButton);
      super.func_73864_a(mouseX, mouseY, mouseButton);
   }

   public void func_73876_c() {
      this.awpForceSlot0Field.func_146178_a();
      this.awpScopeField.func_146178_a();
      this.awpShootField.func_146178_a();
      this.awpForceSlot2Field.func_146178_a();
      this.awpMaxAttemptsField.func_146178_a();
      this.awpMinDelayField.func_146178_a();
      this.qsSwapWaitField.func_146178_a();
      this.qsPreUseField.func_146178_a();
      this.qsUseField.func_146178_a();
      this.qsPostUseField.func_146178_a();
      this.qsSwapBackField.func_146178_a();
      this.qsMaxAttemptsField.func_146178_a();
   }

   public void func_146274_d() throws IOException {
      super.func_146274_d();
      int wheel = Mouse.getEventDWheel();
      if (wheel != 0) {
         if (wheel > 0) {
            this.scrollOffset = Math.min(0, this.scrollOffset + 10);
         } else {
            this.scrollOffset = Math.max(-100, this.scrollOffset - 10);
         }

         this.func_73866_w_();
      }

   }

   public boolean func_73868_f() {
      return false;
   }
}
