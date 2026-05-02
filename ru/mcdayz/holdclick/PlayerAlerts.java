package ru.mcdayz.holdclick;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.TextComponentString;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent.Phase;

public class PlayerAlerts {
   private final Minecraft mc = Minecraft.func_71410_x();
   private final Set<UUID> playersInRadius = new HashSet();

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent event) {
      if (event.phase == Phase.END && this.mc.field_71439_g != null && this.mc.field_71441_e != null && Settings.playerAlertEnabled) {
         StringBuilder alertMessage = new StringBuilder();
         boolean foundNew = false;
         Set<UUID> currentTickPlayers = new HashSet();

         for(EntityPlayer other : this.mc.field_71441_e.field_73010_i) {
            if (other != null && other != this.mc.field_71439_g && !other.field_70128_L) {
               String formattedName = other.func_145748_c_().func_150254_d();
               if (!formattedName.contains("§a") && !formattedName.contains("§e") && !formattedName.contains("Труп")) {
                  double dist = (double)this.mc.field_71439_g.func_70032_d(other);
                  UUID id = other.func_110124_au();
                  if (dist <= (double)Settings.alertDistance) {
                     currentTickPlayers.add(id);
                     if (!this.playersInRadius.contains(id)) {
                        if (alertMessage.length() > 0) {
                           alertMessage.append(", ");
                        }

                        alertMessage.append("§f").append(other.func_70005_c_()).append(" (§7").append((int)dist).append("м§f)");
                        this.playersInRadius.add(id);
                        foundNew = true;
                     }
                  }
               }
            }
         }

         this.playersInRadius.removeIf((idx) -> !currentTickPlayers.contains(idx));
         if (foundNew && alertMessage.length() > 0) {
            this.mc.field_71456_v.func_146158_b().func_146227_a(new TextComponentString("§8[§4!§8] §cРЯДОМ: " + alertMessage.toString()));
         }

      }
   }
}
