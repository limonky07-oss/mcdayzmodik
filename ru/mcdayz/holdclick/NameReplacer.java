package ru.mcdayz.holdclick;

import java.lang.reflect.Field;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.client.event.RenderPlayerEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public class NameReplacer {
   private final Minecraft mc = Minecraft.func_71410_x();
   private static Field cachedNameField = null;

   @SubscribeEvent(
      priority = EventPriority.HIGHEST
   )
   public void onClientTick(TickEvent.ClientTickEvent event) {
      if (this.mc.field_71441_e != null && this.mc.field_71439_g != null) {
         for(EntityPlayer player : this.mc.field_71441_e.field_73010_i) {
            this.replacePlayerName(player);
         }

      }
   }

   @SubscribeEvent(
      priority = EventPriority.HIGHEST
   )
   public void onRenderPlayer(RenderPlayerEvent.Pre event) {
      this.replacePlayerName(event.getEntityPlayer());
   }

   private void replacePlayerName(EntityPlayer player) {
      if (player != null && this.mc.field_71439_g != null) {
         String originalName = player.func_70005_c_();
         String newName = null;
         if (player == this.mc.field_71439_g && Settings.fakeNameEnabled && !Settings.fakeName.isEmpty()) {
            newName = Settings.fakeName;
         } else if (Settings.customPlayerNames.containsKey(originalName)) {
            newName = (String)Settings.customPlayerNames.get(originalName);
         }

         if (newName != null && !newName.equals(originalName)) {
            try {
               player.func_96094_a(newName);
               player.func_174805_g(false);
            } catch (Exception var5) {
            }
         }

      }
   }

   static {
      try {
         String[] fieldNames = new String[]{"cachedUniqueIdString", "name", "field_146103_bH"};

         for(String fieldName : fieldNames) {
            try {
               cachedNameField = EntityPlayer.class.getDeclaredField(fieldName);
               cachedNameField.setAccessible(true);
               break;
            } catch (NoSuchFieldException var6) {
            }
         }
      } catch (Exception e) {
         e.printStackTrace();
      }

   }
}
