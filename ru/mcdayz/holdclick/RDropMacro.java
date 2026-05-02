package ru.mcdayz.holdclick;

import net.minecraft.client.Minecraft;
import net.minecraft.network.play.client.CPacketHeldItemChange;
import net.minecraft.network.play.client.CPacketPlayerDigging;
import net.minecraft.network.play.client.CPacketPlayerDigging.Action;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent.Phase;
import org.lwjgl.input.Keyboard;

public class RDropMacro {
   private boolean wasPressed = false;

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent event) {
      if (event.phase == Phase.END) {
         Minecraft mc = Minecraft.func_71410_x();
         if (mc.field_71439_g != null && mc.field_71441_e != null) {
            if (mc.field_71462_r != null) {
               this.wasPressed = Keyboard.isKeyDown(33);
            } else {
               boolean isRDown = Keyboard.isKeyDown(33);
               if (isRDown && !this.wasPressed) {
                  this.performSequence(mc);
               }

               this.wasPressed = isRDown;
            }
         }
      }
   }

   private void performSequence(Minecraft mc) {
      mc.field_71439_g.field_71071_by.field_70461_c = 0;
      mc.func_147114_u().func_147297_a(new CPacketHeldItemChange(0));
      mc.field_71442_b.func_78765_e();
      mc.func_147114_u().func_147297_a(new CPacketPlayerDigging(Action.DROP_ITEM, mc.field_71439_g.func_180425_c(), EnumFacing.DOWN));
   }
}
