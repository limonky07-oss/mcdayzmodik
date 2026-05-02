package ru.mcdayz.holdclick;

import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager.DestFactor;
import net.minecraft.client.renderer.GlStateManager.SourceFactor;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

public class WeaponScanner {
   private static final Minecraft mc = Minecraft.func_71410_x();
   private static final Pattern ammoPattern = Pattern.compile("(?:<<|«|\\<|\\s|^)\\s*(\\d+)\\s*(?:>>|»|\\>|\\s|$)");

   public static void init() {
      MinecraftForge.EVENT_BUS.register(new WeaponScanner());
   }

   @SubscribeEvent
   public void onKeyInput(InputEvent.KeyInputEvent event) {
      if (Keyboard.getEventKeyState() && Keyboard.getEventKey() == Settings.scannerKey && mc.field_71462_r == null) {
         mc.func_147108_a(new ConfigGui());
      }

   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent event) {
      if (mc.field_71439_g != null && mc.field_71441_e != null) {
         float pt = event.getPartialTicks();
         double pX = mc.field_71439_g.field_70142_S + (mc.field_71439_g.field_70165_t - mc.field_71439_g.field_70142_S) * (double)pt;
         double pY = mc.field_71439_g.field_70137_T + (mc.field_71439_g.field_70163_u - mc.field_71439_g.field_70137_T) * (double)pt;
         double pZ = mc.field_71439_g.field_70136_U + (mc.field_71439_g.field_70161_v - mc.field_71439_g.field_70136_U) * (double)pt;

         for(EntityPlayer p : mc.field_71441_e.field_73010_i) {
            if (p != mc.field_71439_g && !p.field_70128_L && !p.func_82150_aj()) {
               ItemStack stack = p.func_184614_ca();
               if (!stack.func_190926_b()) {
                  String ammo = this.getAmmoCount(stack);
                  if (ammo != null) {
                     double tX = p.field_70142_S + (p.field_70165_t - p.field_70142_S) * (double)pt;
                     double tY = p.field_70137_T + (p.field_70163_u - p.field_70137_T) * (double)pt;
                     double tZ = p.field_70136_U + (p.field_70161_v - p.field_70136_U) * (double)pt;
                     double relX = tX - pX;
                     double relY = tY - pY;
                     double relZ = tZ - pZ;
                     double dist = Math.sqrt(relX * relX + relY * relY + relZ * relZ);
                     this.renderFloatingText(ammo, relX, relY, relZ, dist);
                  }
               }
            }
         }

      }
   }

   private void renderFloatingText(String text, double x, double y, double z, double dist) {
      GlStateManager.func_179094_E();
      GlStateManager.func_179123_a();
      GlStateManager.func_179097_i();
      GlStateManager.func_179132_a(false);
      GL11.glDepthFunc(519);
      GlStateManager.func_179140_f();
      GlStateManager.func_179119_h();
      GlStateManager.func_179106_n();
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
      OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, 240.0F, 240.0F);
      GlStateManager.func_179138_g(OpenGlHelper.field_77476_b);
      GlStateManager.func_179090_x();
      GlStateManager.func_179138_g(OpenGlHelper.field_77478_a);
      double dynamicHeight = (double)Settings.scannerHeight + dist * 0.02;
      GlStateManager.func_179137_b(x, y + dynamicHeight, z);
      GlStateManager.func_179114_b(-mc.func_175598_ae().field_78735_i, 0.0F, 1.0F, 0.0F);
      GlStateManager.func_179114_b(mc.func_175598_ae().field_78732_j, 1.0F, 0.0F, 0.0F);
      GlStateManager.func_179109_b(Settings.scannerSide, 0.0F, 0.0F);
      float multiplier = (float)(dist / (double)8.0F);
      if (multiplier < 1.0F) {
         multiplier = 1.0F;
      }

      float finalScale = Settings.scannerScale * multiplier;
      GlStateManager.func_179152_a(-finalScale, -finalScale, finalScale);
      GlStateManager.func_179147_l();
      GlStateManager.func_187428_a(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_SRC_ALPHA, SourceFactor.ONE, DestFactor.ZERO);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
      int strWidth = mc.field_71466_p.func_78256_a(text);
      int halfWidth = strWidth / 2;
      GlStateManager.func_179090_x();
      GlStateManager.func_179118_c();
      Tessellator tess = Tessellator.func_178181_a();
      BufferBuilder buf = tess.func_178180_c();
      buf.func_181668_a(7, DefaultVertexFormats.field_181706_f);
      buf.func_181662_b((double)(-halfWidth - 1), (double)-1.0F, (double)0.0F).func_181669_b(0, 0, 0, 150).func_181675_d();
      buf.func_181662_b((double)(-halfWidth - 1), (double)8.0F, (double)0.0F).func_181669_b(0, 0, 0, 150).func_181675_d();
      buf.func_181662_b((double)(halfWidth + 1), (double)8.0F, (double)0.0F).func_181669_b(0, 0, 0, 150).func_181675_d();
      buf.func_181662_b((double)(halfWidth + 1), (double)-1.0F, (double)0.0F).func_181669_b(0, 0, 0, 150).func_181675_d();
      tess.func_78381_a();
      GlStateManager.func_179098_w();
      GlStateManager.func_179141_d();
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
      mc.field_71466_p.func_175063_a(text, (float)(-halfWidth), 0.0F, -256);
      GlStateManager.func_179138_g(OpenGlHelper.field_77476_b);
      GlStateManager.func_179098_w();
      GlStateManager.func_179138_g(OpenGlHelper.field_77478_a);
      GlStateManager.func_179084_k();
      GL11.glDepthFunc(515);
      GlStateManager.func_179126_j();
      GlStateManager.func_179132_a(true);
      GlStateManager.func_179145_e();
      GlStateManager.func_179142_g();
      GlStateManager.func_179127_m();
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.func_179099_b();
      GlStateManager.func_179121_F();
   }

   private String getAmmoCount(ItemStack stack) {
      if (stack.func_77942_o()) {
         NBTTagCompound n = stack.func_77978_p();
         String[] keys = new String[]{"ammo", "curAmmo", "Bullets", "m_ammo"};

         for(String key : keys) {
            if (n.func_74764_b(key) && n.func_74762_e(key) >= 0) {
               return String.valueOf(n.func_74762_e(key));
            }
         }
      }

      String displayName = stack.func_82833_r();
      Matcher m = ammoPattern.matcher(displayName);
      return m.find() ? m.group(1) : null;
   }

   public static class ConfigGui extends GuiScreen {
      public void func_73863_a(int mouseX, int mouseY, float partialTicks) {
         this.func_146276_q_();
         this.func_73732_a(this.field_146289_q, "§6Weapon Scanner Настройка", this.field_146294_l / 2, 40, 16777215);
         this.func_73732_a(this.field_146289_q, "§eКлавиша: §f" + Keyboard.getKeyName(Settings.scannerKey), this.field_146294_l / 2, 80, 16777215);
         String status = String.format("H: %.2f | S: %.2f | Size: %.3f", Settings.scannerHeight, Settings.scannerSide, Settings.scannerScale);
         this.func_73732_a(this.field_146289_q, "§a" + status, this.field_146294_l / 2, 110, 16777215);
         super.func_73863_a(mouseX, mouseY, partialTicks);
      }

      public void func_146274_d() throws IOException {
         super.func_146274_d();
         int d = Mouse.getEventDWheel();
         if (d != 0) {
            float step = func_146272_n() ? 0.001F : 0.005F;
            Settings.scannerScale = Math.max(0.001F, Settings.scannerScale + (d > 0 ? step : -step));
         }

      }

      protected void func_73869_a(char typedChar, int keyCode) throws IOException {
         float move = func_146272_n() ? 0.05F : 0.2F;
         if (keyCode == 200) {
            Settings.scannerHeight += move;
         }

         if (keyCode == 208) {
            Settings.scannerHeight -= move;
         }

         if (keyCode == 203) {
            Settings.scannerSide -= move;
         }

         if (keyCode == 205) {
            Settings.scannerSide += move;
         }

         if (keyCode == 1 || keyCode == Settings.scannerKey) {
            this.field_146297_k.func_147108_a((GuiScreen)null);
         }

      }

      public void func_146281_b() {
         Config.save();
      }

      public boolean func_73868_f() {
         return false;
      }
   }
}
