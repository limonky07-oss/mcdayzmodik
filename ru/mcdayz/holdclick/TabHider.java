package ru.mcdayz.holdclick;

import net.minecraft.client.Minecraft;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent.ElementType;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent.Phase;

public class TabHider {
   private final Minecraft mc = Minecraft.func_71410_x();

   @SubscribeEvent(
      priority = EventPriority.HIGHEST
   )
   public void onRenderOverlay(RenderGameOverlayEvent.Pre event) {
      if (Settings.hideTabEnabled && event.getType() == ElementType.PLAYER_LIST) {
         event.setCanceled(true);
      }

      if (Settings.hideScoreboardEnabled && event.getType() == ElementType.ALL) {
         this.hideScoreboard();
      }

   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent event) {
      if (event.phase == Phase.START && Settings.hideScoreboardEnabled) {
         this.hideScoreboard();
      }

   }

   private void hideScoreboard() {
      if (this.mc.field_71456_v != null && this.mc.field_71441_e != null && this.mc.field_71441_e.func_96441_U() != null && this.mc.field_71441_e.func_96441_U().func_96539_a(1) != null) {
         this.mc.field_71441_e.func_96441_U().func_96530_a(1, (ScoreObjective)null);
      }

   }
}
