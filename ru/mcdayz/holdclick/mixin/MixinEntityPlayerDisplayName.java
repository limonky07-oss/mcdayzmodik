package ru.mcdayz.holdclick.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.mcdayz.holdclick.Settings;

@Mixin({EntityPlayer.class})
public abstract class MixinEntityPlayerDisplayName {
   @Inject(
      method = {"getDisplayName"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void onGetDisplayName(CallbackInfoReturnable<ITextComponent> cir) {
      try {
         EntityPlayer player = (EntityPlayer)this;
         Minecraft mc = Minecraft.func_71410_x();
         if (mc == null || mc.field_71439_g == null) {
            return;
         }

         String originalName = player.func_70005_c_();
         if (originalName == null) {
            return;
         }

         String newName = null;
         if (player.func_110124_au().equals(mc.field_71439_g.func_110124_au()) && Settings.fakeNameEnabled && !Settings.fakeName.isEmpty()) {
            newName = Settings.fakeName;
         } else if (Settings.customPlayerNames.containsKey(originalName)) {
            newName = (String)Settings.customPlayerNames.get(originalName);
         }

         if (newName != null && !newName.isEmpty()) {
            cir.setReturnValue(new TextComponentString(newName));
         }
      } catch (Exception var6) {
      }

   }
}
