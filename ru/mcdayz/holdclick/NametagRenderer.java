package ru.mcdayz.holdclick;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.renderer.GlStateManager.DestFactor;
import net.minecraft.client.renderer.GlStateManager.SourceFactor;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Enchantments;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.client.event.RenderPlayerEvent;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class NametagRenderer {
   private final Minecraft mc = Minecraft.func_71410_x();
   private static Field renderNameField = null;
   private static final Map<Enchantment, String> SHORT;

   @SubscribeEvent(
      priority = EventPriority.HIGHEST
   )
   public void onRenderPlayerPre(RenderPlayerEvent.Pre event) {
      EntityPlayer player = event.getEntityPlayer();
      player.func_174805_g(false);
      player.func_96094_a("");
      if (renderNameField != null) {
         try {
            renderNameField.set(event.getRenderer(), false);
         } catch (Exception var4) {
         }
      }

   }

   @SubscribeEvent(
      priority = EventPriority.HIGHEST
   )
   public void onRenderPlayerSpecialsPre(RenderPlayerEvent.Specials.Pre event) {
      event.setCanceled(true);
   }

   @SubscribeEvent(
      priority = EventPriority.HIGHEST
   )
   public void onRenderLivingSpecialsPre(RenderLivingEvent.Specials.Pre event) {
      if (event.getEntity() instanceof EntityPlayer) {
         event.setCanceled(true);
      }

   }

   @SubscribeEvent(
      priority = EventPriority.HIGHEST
   )
   public void onRenderPlayerNamePre(RenderPlayerEvent.Specials.Pre event) {
      event.setCanceled(true);
   }

   @SubscribeEvent
   public void onRenderWorldLast(RenderWorldLastEvent event) {
      if (Settings.nametagsEnabled) {
         if (this.mc.field_71441_e != null && this.mc.field_71439_g != null) {
            float pt = event.getPartialTicks();
            RenderManager rm = this.mc.func_175598_ae();
            double vx = rm.field_78730_l;
            double vy = rm.field_78731_m;
            double vz = rm.field_78728_n;
            double maxDistSq = BrightNametags.renderDistance * BrightNametags.renderDistance;
            GlStateManager.func_179140_f();
            GlStateManager.func_179097_i();
            GlStateManager.func_179147_l();
            GlStateManager.func_187428_a(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_SRC_ALPHA, SourceFactor.ONE, DestFactor.ZERO);
            GlStateManager.func_179098_w();

            for(EntityPlayer player : this.mc.field_71441_e.field_73010_i) {
               if ((player != this.mc.field_71439_g || this.mc.field_71474_y.field_74320_O != 0) && !player.func_82150_aj()) {
                  double distSq = this.mc.field_71439_g.func_70068_e(player);
                  if (!(distSq > maxDistSq)) {
                     double ix = player.field_70142_S + (player.field_70165_t - player.field_70142_S) * (double)pt - vx;
                     double iy = player.field_70137_T + (player.field_70163_u - player.field_70137_T) * (double)pt - vy + (double)player.field_70131_O + (double)0.5F;
                     double iz = player.field_70136_U + (player.field_70161_v - player.field_70136_U) * (double)pt - vz;
                     this.renderTag(player, ix, iy, iz, rm, pt, distSq);
                  }
               }
            }

            GlStateManager.func_179126_j();
            GlStateManager.func_179145_e();
            GlStateManager.func_179084_k();
            GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
         }
      }
   }

   private void renderTag(EntityPlayer player, double x, double y, double z, RenderManager rm, float pt, double distSq) {
      FontRenderer fr = this.mc.field_71466_p;
      String realName = player.func_70005_c_();
      if (realName == null || !realName.contains("Труп игрока")) {
         double distance = Math.sqrt(distSq);
         float baseScale = 0.02666667F * BrightNametags.nametagScale;
         float distanceMultiplier = 1.0F;
         if (distance > (double)10.0F) {
            distanceMultiplier = 1.0F + Math.min(1.5F, (float)(distance - (double)10.0F) / 40.0F);
         }

         float scale = baseScale * distanceMultiplier;
         String name = player.func_145748_c_().func_150254_d();
         if (Settings.customPlayerNames.containsKey(realName)) {
            String customName = (String)Settings.customPlayerNames.get(realName);
            name = name.replace(realName, customName);
         }

         if (player == this.mc.field_71439_g && Settings.fakeNameEnabled && !Settings.fakeName.isEmpty()) {
            name = name.replace(realName, Settings.fakeName);
         }

         float hp = player.func_110143_aJ();
         float maxHp = player.func_110138_aP();
         float ratio = maxHp > 0.0F ? hp / maxHp : 0.0F;
         String hpText = String.format(" %.1f❤", hp);
         int hpColor = ratio > 0.66F ? -11141291 : (ratio > 0.33F ? -171 : -43691);
         List<ItemStack> armorPieces = new ArrayList();

         for(int i = 3; i >= 0; --i) {
            ItemStack s = (ItemStack)player.field_71071_by.field_70460_b.get(i);
            if (!s.func_190926_b()) {
               armorPieces.add(s);
            }
         }

         ItemStack mainHand = player.func_184586_b(EnumHand.MAIN_HAND);
         ItemStack offHand = player.func_184586_b(EnumHand.OFF_HAND);
         boolean showArmor = BrightNametags.showArmor;
         boolean showEnchants = BrightNametags.showEnchants;
         boolean showHP = BrightNametags.showHP;
         boolean hasMain = !mainHand.func_190926_b() && showArmor;
         boolean hasOff = !offHand.func_190926_b() && showArmor;
         boolean hasArmor = !armorPieces.isEmpty() && showArmor;
         List<List<String>> armorEnchants = new ArrayList();
         int maxEnchLines = 0;
         if (hasArmor && showEnchants) {
            for(ItemStack piece : armorPieces) {
               List<String> lines = this.getEnchantLines(piece);
               armorEnchants.add(lines);
               if (lines.size() > maxEnchLines) {
                  maxEnchLines = lines.size();
               }
            }
         }

         int itemSize = 16;
         int itemGap = 2;
         int handGap = 6;
         int armorRowWidth = 0;
         if (hasArmor) {
            armorRowWidth = armorPieces.size() * itemSize + (armorPieces.size() - 1) * itemGap;
         }

         List<ItemStack> rowItems = new ArrayList();
         List<Integer> rowXPositions = new ArrayList();
         int totalWidth = 0;
         if (hasMain) {
            totalWidth += itemSize + handGap;
         }

         totalWidth += armorRowWidth;
         if (hasOff) {
            totalWidth += handGap + itemSize;
         }

         if (!hasArmor && !hasMain && !hasOff) {
            totalWidth = 0;
         }

         int cursorX = -totalWidth / 2;
         if (hasMain) {
            rowItems.add(mainHand);
            rowXPositions.add(cursorX);
            cursorX += itemSize + handGap;
         }

         if (hasArmor) {
            for(int i = 0; i < armorPieces.size(); ++i) {
               rowItems.add(armorPieces.get(i));
               rowXPositions.add(cursorX);
               cursorX += itemSize + itemGap;
            }

            cursorX -= itemGap;
            cursorX += handGap;
         }

         if (hasOff) {
            rowItems.add(offHand);
            rowXPositions.add(cursorX);
         }

         int nickY = 0;
         int itemRowY = -20;
         int enchBaseY = itemRowY - (maxEnchLines > 0 ? maxEnchLines * 9 + 2 : 0);
         GlStateManager.func_179094_E();
         GlStateManager.func_179109_b((float)x, (float)y, (float)z);
         GlStateManager.func_187432_a(0.0F, 1.0F, 0.0F);
         GlStateManager.func_179114_b(-rm.field_78735_i, 0.0F, 1.0F, 0.0F);
         float pitchMult = this.mc.field_71474_y.field_74320_O == 2 ? -1.0F : 1.0F;
         GlStateManager.func_179114_b(pitchMult * rm.field_78732_j, 1.0F, 0.0F, 0.0F);
         GlStateManager.func_179152_a(-scale, -scale, scale);
         String fullText = showHP ? name + hpText : name;
         int nameW = fr.func_78256_a(name);
         int totalW = fr.func_78256_a(fullText);
         int sx = -totalW / 2;
         fr.func_175063_a(name, (float)sx, (float)nickY, -1);
         if (showHP) {
            fr.func_175063_a(hpText, (float)(sx + nameW), (float)nickY, hpColor);
         }

         if (hasArmor && showEnchants && maxEnchLines > 0) {
            int aIdx = hasMain ? 1 : 0;

            for(int i = 0; i < armorPieces.size(); ++i) {
               List<String> lines = (List)armorEnchants.get(i);
               if (!lines.isEmpty()) {
                  sx = (Integer)rowXPositions.get(aIdx + i) + itemSize / 2;
                  int startY = enchBaseY + (maxEnchLines - lines.size()) * 9;

                  for(int j = 0; j < lines.size(); ++j) {
                     String line = (String)lines.get(j);
                     int lw = fr.func_78256_a(line);
                     fr.func_175063_a(line, (float)(sx - lw / 2), (float)(startY + j * 9), -5570646);
                  }
               }
            }
         }

         if (!rowItems.isEmpty()) {
            this.renderItems(fr, rowItems, rowXPositions, itemRowY);
         }

         GlStateManager.func_179121_F();
      }
   }

   private void renderItems(FontRenderer fr, List<ItemStack> items, List<Integer> xPositions, int yPos) {
      RenderItem renderItem = this.mc.func_175599_af();
      RenderHelper.func_74520_c();
      GlStateManager.func_179091_B();
      GlStateManager.func_179142_g();
      renderItem.field_77023_b = 0.0F;

      for(int i = 0; i < items.size(); ++i) {
         ItemStack stack = (ItemStack)items.get(i);
         int px = (Integer)xPositions.get(i);
         GlStateManager.func_179094_E();
         GlStateManager.func_179109_b((float)px, (float)yPos, 0.0F);
         GlStateManager.func_179139_a((double)1.0F, (double)1.0F, 0.01);
         renderItem.func_180450_b(stack, 0, 0);
         renderItem.func_180453_a(fr, stack, 0, 0, (String)null);
         GlStateManager.func_179121_F();
      }

      RenderHelper.func_74518_a();
      GlStateManager.func_179101_C();
      GlStateManager.func_179119_h();
   }

   private List<String> getEnchantLines(ItemStack stack) {
      List<String> lines = new ArrayList();
      if (stack.func_190926_b()) {
         return lines;
      } else {
         Map<Enchantment, Integer> enchants = EnchantmentHelper.func_82781_a(stack);

         for(Map.Entry<Enchantment, Integer> entry : enchants.entrySet()) {
            String s = this.getShortName((Enchantment)entry.getKey());
            int level = (Integer)entry.getValue();
            if (level > 1 || ((Enchantment)entry.getKey()).func_77325_b() > 1) {
               s = s + level;
            }

            lines.add(s);
         }

         return lines;
      }
   }

   private String getShortName(Enchantment ench) {
      String s = (String)SHORT.get(ench);
      if (s != null) {
         return s;
      } else {
         String name = ench.func_77316_c(1).replaceAll("\\s+[IVXLCDM]+$", "").trim();
         return name.length() <= 3 ? name : name.substring(0, 3);
      }
   }

   static {
      try {
         String[] fieldNames = new String[]{"renderName", "field_188301_f", "f"};

         for(String fieldName : fieldNames) {
            try {
               renderNameField = Render.class.getDeclaredField(fieldName);
               renderNameField.setAccessible(true);
               break;
            } catch (NoSuchFieldException var6) {
            }
         }
      } catch (Exception e) {
         e.printStackTrace();
      }

      SHORT = new LinkedHashMap();
      SHORT.put(Enchantments.field_180310_c, "P");
      SHORT.put(Enchantments.field_77329_d, "FP");
      SHORT.put(Enchantments.field_185297_d, "BP");
      SHORT.put(Enchantments.field_180308_g, "PP");
      SHORT.put(Enchantments.field_92091_k, "Th");
      SHORT.put(Enchantments.field_185307_s, "Unb");
      SHORT.put(Enchantments.field_185300_i, "DS");
      SHORT.put(Enchantments.field_185301_j, "FW");
      SHORT.put(Enchantments.field_180309_e, "FF");
      SHORT.put(Enchantments.field_185299_g, "AA");
      SHORT.put(Enchantments.field_185298_f, "Rsp");
      SHORT.put(Enchantments.field_185296_A, "Mnd");
      SHORT.put(Enchantments.field_185302_k, "Sh");
      SHORT.put(Enchantments.field_185303_l, "Sm");
      SHORT.put(Enchantments.field_180312_n, "BoA");
      SHORT.put(Enchantments.field_180313_o, "KB");
      SHORT.put(Enchantments.field_77334_n, "FA");
      SHORT.put(Enchantments.field_185304_p, "Lt");
      SHORT.put(Enchantments.field_191530_r, "Sw");
      SHORT.put(Enchantments.field_185309_u, "Pw");
      SHORT.put(Enchantments.field_185310_v, "Pu");
      SHORT.put(Enchantments.field_185311_w, "Fl");
      SHORT.put(Enchantments.field_185312_x, "Inf");
      SHORT.put(Enchantments.field_185305_q, "Eff");
      SHORT.put(Enchantments.field_185306_r, "ST");
      SHORT.put(Enchantments.field_185308_t, "Frt");
   }
}
