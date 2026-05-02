package ru.mcdayz.holdclick.mixin;

import java.util.regex.Pattern;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiPlayerTabOverlay;
import net.minecraft.client.network.NetworkPlayerInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.mcdayz.holdclick.Settings;

@Mixin({GuiPlayerTabOverlay.class})
public abstract class MixinGuiPlayerTabOverlay {
   @Inject(
      method = {"getPlayerName"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void onGetPlayerName(NetworkPlayerInfo networkPlayerInfoIn, CallbackInfoReturnable<String> cir) {
      try {
         Minecraft mc = Minecraft.func_71410_x();
         if (mc == null || mc.field_71439_g == null) {
            return;
         }

         String originalName = (String)cir.getReturnValue();
         if (originalName == null) {
            return;
         }

         String realName = networkPlayerInfoIn.func_178845_a().getName();
         if (realName == null) {
            return;
         }

         if (realName.contains("Труп игрока")) {
            cir.setReturnValue("");
            return;
         }

         String newName = null;
         if (networkPlayerInfoIn.func_178845_a().getId().equals(mc.field_71439_g.func_110124_au()) && Settings.fakeNameEnabled && !Settings.fakeName.isEmpty()) {
            newName = Settings.fakeName;
         } else if (Settings.customPlayerNames.containsKey(realName)) {
            newName = (String)Settings.customPlayerNames.get(realName);
         }

         if (newName != null && !newName.isEmpty()) {
            String modifiedName = this.replaceIgnoreCase(originalName, realName, newName);
            cir.setReturnValue(modifiedName);
         }
      } catch (Exception var8) {
      }

   }

   private String replaceIgnoreCase(String text, String target, String replacement) {
      return text.replaceAll("(?i)" + Pattern.quote(target), replacement);
   }
}
