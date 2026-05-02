package ru.mcdayz.holdclick;

import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.init.MobEffects;
import net.minecraft.util.MovementInput;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent.Phase;

public class AutoSprint {
   private final Minecraft mc = Minecraft.func_71410_x();
   private int sprintDelay = 0;

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent event) {
      if (event.phase == Phase.START) {
         if (Settings.autoSprintEnabled) {
            if (this.mc.field_71439_g != null && this.mc.field_71441_e != null) {
               EntityPlayerSP player = this.mc.field_71439_g;
               if (this.sprintDelay > 0) {
                  --this.sprintDelay;
               } else {
                  if (this.shouldSprint(player)) {
                     if (!player.func_70051_ag()) {
                        this.sprintDelay = 2;
                     }

                     player.func_70031_b(true);
                  }

               }
            }
         }
      }
   }

   private boolean shouldSprint(EntityPlayerSP player) {
      if (player.func_70093_af()) {
         return false;
      } else if (player.func_184587_cr()) {
         return false;
      } else if (player.field_70123_F) {
         return false;
      } else if (player.func_70090_H() && !player.field_71075_bZ.field_75100_b) {
         return false;
      } else if (player.func_180799_ab()) {
         return false;
      } else if (player.func_184218_aH()) {
         return false;
      } else if (player.func_71024_bL().func_75116_a() <= 6) {
         return false;
      } else {
         MovementInput input = player.field_71158_b;
         if (input.field_192832_b <= 0.0F) {
            return false;
         } else {
            return !player.func_70644_a(MobEffects.field_76440_q);
         }
      }
   }
}
