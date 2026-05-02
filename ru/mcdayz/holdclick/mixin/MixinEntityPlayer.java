package ru.mcdayz.holdclick.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.mcdayz.holdclick.Settings;

@Mixin({EntityPlayer.class})
public abstract class MixinEntityPlayer {
   @Inject(
      method = {"getName"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void onGetName(CallbackInfoReturnable<String> cir) {
      try {
         EntityPlayer player = (EntityPlayer)this;
         Minecraft mc = Minecraft.func_71410_x();
         if (mc == null || mc.field_71439_g == null) {
            return;
         }

         String originalName = (String)cir.getReturnValue();
         if (originalName == null) {
            return;
         }

         if (player.func_110124_au().equals(mc.field_71439_g.func_110124_au()) && Settings.fakeNameEnabled && !Settings.fakeName.isEmpty()) {
            cir.setReturnValue(Settings.fakeName);
            return;
         }

         if (Settings.customPlayerNames.containsKey(originalName)) {
            String customName = (String)Settings.customPlayerNames.get(originalName);
            if (customName != null && !customName.isEmpty()) {
               cir.setReturnValue(customName);
            }
         }
      } catch (Exception var6) {
      }

   }
}
