package ru.mcdayz.holdclick;

import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.Slot;
import net.minecraft.network.play.server.SPacketWindowItems;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent.Phase;

public class ChestStealer {
   private final Minecraft mc = Minecraft.func_71410_x();
   public SPacketWindowItems packet;
   public int ticks = 0;

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent event) {
      if (Settings.chestStealerEnabled) {
         if (this.mc.field_71441_e != null && this.mc.field_71439_g != null && this.mc.field_71439_g.func_110124_au() != null) {
            if (event.phase == Phase.START) {
               EntityPlayerSP player = this.mc.field_71439_g;
               if (!this.mc.field_71415_G && this.packet != null && player.field_71070_bA.field_75152_c == this.packet.func_148911_c() && this.mc.field_71462_r instanceof GuiChest) {
                  if (!this.isContainerEmpty(player.field_71070_bA)) {
                     for(int i = 0; i < player.field_71070_bA.field_75151_b.size() - 36; ++i) {
                        Slot slot = player.field_71070_bA.func_75139_a(i);
                        if (slot.func_75216_d() && slot.func_75211_c() != null && this.ticks >= Settings.chestStealerDelay) {
                           this.mc.field_71442_b.func_187098_a(player.field_71070_bA.field_75152_c, i, 1, ClickType.QUICK_MOVE, player);
                           this.ticks = 0;
                        }
                     }

                     ++this.ticks;
                  } else {
                     player.func_71053_j();
                     this.packet = null;
                  }
               }

            }
         }
      }
   }

   boolean isContainerEmpty(Container container) {
      boolean temp = true;
      int i = 0;

      for(int slotAmount = container.field_75151_b.size() == 90 ? 54 : 35; i < slotAmount; ++i) {
         if (container.func_75139_a(i).func_75216_d()) {
            temp = false;
         }
      }

      return temp;
   }

   public void onPacketReceive(SPacketWindowItems packet) {
      if (Settings.chestStealerEnabled) {
         this.packet = packet;
      }

   }
}
