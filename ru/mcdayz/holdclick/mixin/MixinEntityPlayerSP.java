package ru.mcdayz.holdclick.mixin;

import net.minecraft.client.entity.EntityPlayerSP;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.mcdayz.holdclick.Settings;

@Mixin({EntityPlayerSP.class})
public abstract class MixinEntityPlayerSP {
   @Inject(
      method = {"getName"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void onGetName(CallbackInfoReturnable<String> cir) {
      try {
         if (Settings.fakeNameEnabled && !Settings.fakeName.isEmpty()) {
            cir.setReturnValue(Settings.fakeName);
         }
      } catch (Exception var3) {
      }

   }
}
