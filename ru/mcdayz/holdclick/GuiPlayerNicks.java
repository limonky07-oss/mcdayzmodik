package ru.mcdayz.holdclick;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.EntityPlayer;
import org.lwjgl.input.Mouse;

public class GuiPlayerNicks extends GuiScreen {
   private GuiScreen parent;
   private List<EntityPlayer> nearbyPlayers = new ArrayList();
   private List<GuiTextField> nameFields = new ArrayList();
   private int scrollOffset = 0;
   private float animProgress = 0.0F;
   private int maxScroll = 0;

   public GuiPlayerNicks(GuiScreen parent) {
      this.parent = parent;
   }

   public void func_73866_w_() {
      this.field_146292_n.clear();
      this.nameFields.clear();
      this.animProgress = 0.0F;
      Minecraft mc = Minecraft.func_71410_x();
      if (mc.field_71441_e != null) {
         this.nearbyPlayers.clear();

         for(EntityPlayer player : mc.field_71441_e.field_73010_i) {
            if (player != mc.field_71439_g) {
               this.nearbyPlayers.add(player);
            }
         }
      }

      ScaledResolution sr = new ScaledResolution(mc);
      int centerX = sr.func_78326_a() / 2;
      int centerY = sr.func_78328_b() / 2;
      int fieldY = centerY - 80;

      for(int i = 0; i < this.nearbyPlayers.size(); ++i) {
         EntityPlayer player = (EntityPlayer)this.nearbyPlayers.get(i);
         GuiTextField field = new GuiTextField(i, this.field_146289_q, centerX - 80, fieldY + i * 30, 160, 20);
         field.func_146203_f(16);
         String realName = player.func_70005_c_();
         String customName = (String)Settings.customPlayerNames.getOrDefault(realName, "");
         field.func_146180_a(customName);
         this.nameFields.add(field);
      }

      this.maxScroll = Math.max(0, this.nearbyPlayers.size() - 6);
      this.field_146292_n.add(new GuiButton(1, centerX - 105, centerY + 110, 100, 20, "Сохранить"));
      this.field_146292_n.add(new GuiButton(2, centerX + 5, centerY + 110, 100, 20, "Назад"));
   }

   public void func_73863_a(int mouseX, int mouseY, float partialTicks) {
      this.func_146276_q_();
      this.animProgress = Math.min(1.0F, this.animProgress + 0.15F);
      ScaledResolution sr = new ScaledResolution(this.field_146297_k);
      int centerX = sr.func_78326_a() / 2;
      int centerY = sr.func_78328_b() / 2;
      int boxW = 400;
      int boxH = 280;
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
      String title = "КАСТОМНЫЕ НИКИ ИГРОКОВ";
      int titleW = this.field_146289_q.func_78256_a(title);
      this.field_146289_q.func_175063_a(title, (float)(x + boxW / 2 - titleW / 2), (float)(y + 10), -65536);
      func_73734_a(x + 10, y + 25, x + boxW - 10, y + 26, -13421773);
      if (this.nearbyPlayers.isEmpty()) {
         String noPlayers = "Нет игроков поблизости";
         int npW = this.field_146289_q.func_78256_a(noPlayers);
         this.field_146289_q.func_175063_a(noPlayers, (float)(x + boxW / 2 - npW / 2), (float)(y + boxH / 2), -7829368);
      } else {
         this.field_146289_q.func_175063_a("Игрок", (float)(x + 20), (float)(y + 35), -65536);
         this.field_146289_q.func_175063_a("Кастомный ник", (float)(x + 200), (float)(y + 35), -65536);
         GlStateManager.func_179094_E();
         int listY = y + 50;
         int visibleCount = Math.min(6, this.nearbyPlayers.size());

         for(int i = this.scrollOffset; i < Math.min(this.scrollOffset + visibleCount, this.nearbyPlayers.size()); ++i) {
            EntityPlayer player = (EntityPlayer)this.nearbyPlayers.get(i);
            int displayIndex = i - this.scrollOffset;
            int rowY = listY + displayIndex * 30;
            if (displayIndex % 2 == 0) {
               func_73734_a(x + 10, rowY - 2, x + boxW - 10, rowY + 22, -15790321);
            }

            this.field_146289_q.func_175063_a(player.func_70005_c_(), (float)(x + 20), (float)(rowY + 5), -3355444);
            GuiTextField field = (GuiTextField)this.nameFields.get(i);
            field.field_146210_g = rowY;
            func_73734_a(field.field_146209_f - 5, field.field_146210_g - 2, field.field_146209_f + field.field_146218_h + 5, field.field_146210_g + field.field_146219_i + 2, -15790321);
            func_73734_a(field.field_146209_f - 5, field.field_146210_g - 2, field.field_146209_f + field.field_146218_h + 5, field.field_146210_g - 1, -12303292);
            func_73734_a(field.field_146209_f - 5, field.field_146210_g + field.field_146219_i + 1, field.field_146209_f + field.field_146218_h + 5, field.field_146210_g + field.field_146219_i + 2, -12303292);
            field.func_146194_f();
         }

         GlStateManager.func_179121_F();
         if (this.nearbyPlayers.size() > 6) {
            String scrollInfo = this.scrollOffset + 1 + "-" + Math.min(this.scrollOffset + 6, this.nearbyPlayers.size()) + " из " + this.nearbyPlayers.size();
            this.field_146289_q.func_175063_a(scrollInfo, (float)(x + 20), (float)(y + boxH - 50), -10066330);
            this.field_146289_q.func_175063_a("Прокрутка: колесо мыши", (float)(x + 20), (float)(y + boxH - 35), -12303292);
         }
      }

      GlStateManager.func_179121_F();
      super.func_73863_a(mouseX, mouseY, partialTicks);
   }

   public void func_146274_d() throws IOException {
      super.func_146274_d();
      int wheel = Mouse.getEventDWheel();
      if (wheel != 0) {
         if (wheel > 0) {
            this.scrollOffset = Math.max(0, this.scrollOffset - 1);
         } else {
            this.scrollOffset = Math.min(this.maxScroll, this.scrollOffset + 1);
         }
      }

   }

   protected void func_146284_a(GuiButton button) throws IOException {
      if (button.field_146127_k == 1) {
         for(int i = 0; i < this.nameFields.size() && i < this.nearbyPlayers.size(); ++i) {
            EntityPlayer player = (EntityPlayer)this.nearbyPlayers.get(i);
            String customName = ((GuiTextField)this.nameFields.get(i)).func_146179_b().trim();
            if (!customName.isEmpty()) {
               Settings.customPlayerNames.put(player.func_70005_c_(), customName);
            } else {
               Settings.customPlayerNames.remove(player.func_70005_c_());
            }
         }

         Config.save();
         this.field_146297_k.func_147108_a(this.parent);
      } else if (button.field_146127_k == 2) {
         this.field_146297_k.func_147108_a(this.parent);
      }

   }

   protected void func_73869_a(char typedChar, int keyCode) throws IOException {
      boolean handled = false;
      int visibleCount = Math.min(6, this.nearbyPlayers.size());

      for(int i = this.scrollOffset; i < Math.min(this.scrollOffset + visibleCount, this.nameFields.size()); ++i) {
         if (((GuiTextField)this.nameFields.get(i)).func_146201_a(typedChar, keyCode)) {
            handled = true;
         }
      }

      if (!handled) {
         if (keyCode == 1) {
            this.field_146297_k.func_147108_a(this.parent);
         } else {
            super.func_73869_a(typedChar, keyCode);
         }
      }
   }

   protected void func_73864_a(int mouseX, int mouseY, int mouseButton) throws IOException {
      int visibleCount = Math.min(6, this.nearbyPlayers.size());

      for(int i = this.scrollOffset; i < Math.min(this.scrollOffset + visibleCount, this.nameFields.size()); ++i) {
         ((GuiTextField)this.nameFields.get(i)).func_146192_a(mouseX, mouseY, mouseButton);
      }

      super.func_73864_a(mouseX, mouseY, mouseButton);
   }

   public void func_73876_c() {
      for(GuiTextField field : this.nameFields) {
         field.func_146178_a();
      }

   }

   public boolean func_73868_f() {
      return false;
   }
}
