package ru.mcdayz.holdclick;

import java.util.Calendar;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent.ElementType;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class EventTimers {
   @SubscribeEvent
   public void onRenderOverlay(RenderGameOverlayEvent.Post event) {
      if (event.getType() == ElementType.ALL) {
         Minecraft mc = Minecraft.func_71410_x();
         Calendar c = Calendar.getInstance();
         int min = c.get(12);
         int sec = c.get(13);
         GlStateManager.func_179094_E();
         GlStateManager.func_179139_a(0.9, 0.9, 0.9);
         int aMin = 59 - min;
         String aerStr = min == 0 ? "§aAeroloot сейчас!" : "Aeroloot: " + aMin + "m " + (59 - sec) + "s";
         int aerColor = aMin < 5 ? -65536 : -1;
         mc.field_71466_p.func_175063_a(aerStr, 5.0F, 60.0F, aerColor);
         int wMin;
         if (min < 30) {
            wMin = 29 - min;
         } else {
            wMin = 89 - min;
         }

         String warStr = min == 30 ? "§aWarClan сейчас!" : "WarClan: " + wMin + "m " + (59 - sec) + "s";
         int warColor = wMin < 5 ? -65536 : -1;
         mc.field_71466_p.func_175063_a(warStr, 5.0F, 72.0F, warColor);
         GlStateManager.func_179121_F();
      }
   }
}
