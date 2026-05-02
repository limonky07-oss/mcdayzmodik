package ru.mcdayz.holdclick;

import java.lang.reflect.Field;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiNewChat;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public class ChatBackground {
   private final Minecraft mc = Minecraft.func_71410_x();
   private static Field chatBackgroundField = null;

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent event) {
      if (this.mc.field_71474_y != null && this.mc.field_71456_v != null) {
         if (!Settings.chatBackgroundEnabled) {
            if (chatBackgroundField != null) {
               try {
                  chatBackgroundField.setFloat(this.mc.field_71456_v.func_146158_b(), 0.0F);
               } catch (Exception var4) {
               }
            }

            this.mc.field_71474_y.field_74357_r = 1.0F;
         } else if (chatBackgroundField != null) {
            try {
               float current = chatBackgroundField.getFloat(this.mc.field_71456_v.func_146158_b());
               if (current == 0.0F) {
                  chatBackgroundField.setFloat(this.mc.field_71456_v.func_146158_b(), 0.5F);
               }
            } catch (Exception var3) {
            }
         }

      }
   }

   static {
      try {
         chatBackgroundField = GuiNewChat.class.getDeclaredField("chatBackgroundOpacity");
         chatBackgroundField.setAccessible(true);
      } catch (Exception var1) {
      }

   }
}
