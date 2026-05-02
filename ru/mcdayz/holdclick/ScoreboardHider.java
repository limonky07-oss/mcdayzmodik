package ru.mcdayz.holdclick;

import net.minecraft.client.Minecraft;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public class ScoreboardHider {
   private ScoreObjective savedObjective = null;
   private boolean wasHidden = false;

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent event) {
      Minecraft mc = Minecraft.func_71410_x();
      if (mc.field_71441_e != null && mc.field_71441_e.func_96441_U() != null) {
         if (Settings.hideScoreboardEnabled) {
            ScoreObjective obj = mc.field_71441_e.func_96441_U().func_96539_a(1);
            if (obj != null && !this.wasHidden) {
               this.savedObjective = obj;
               mc.field_71441_e.func_96441_U().func_96530_a(1, (ScoreObjective)null);
               this.wasHidden = true;
            }
         } else if (this.wasHidden && this.savedObjective != null) {
            mc.field_71441_e.func_96441_U().func_96530_a(1, this.savedObjective);
            this.savedObjective = null;
            this.wasHidden = false;
         }

      }
   }
}
