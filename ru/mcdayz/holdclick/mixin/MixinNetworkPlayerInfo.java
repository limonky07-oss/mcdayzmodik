package ru.mcdayz.holdclick.mixin;

import com.mojang.authlib.GameProfile;
import java.util.regex.Pattern;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.mcdayz.holdclick.Settings;

@Mixin({NetworkPlayerInfo.class})
public abstract class MixinNetworkPlayerInfo {
   @Shadow
   public abstract GameProfile func_178845_a();

   @Shadow
   public abstract ITextComponent func_178854_k();

   @Inject(
      method = {"getDisplayName"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void onGetDisplayName(CallbackInfoReturnable<ITextComponent> cir) {
      try {
         Minecraft mc = Minecraft.func_71410_x();
         if (mc == null || mc.field_71439_g == null) {
            return;
         }

         GameProfile profile = this.func_178845_a();
         if (profile == null) {
            return;
         }

         String realName = profile.getName();
         if (realName == null) {
            return;
         }

         if (realName.contains("Труп игрока")) {
            cir.setReturnValue(new TextComponentString(""));
            return;
         }

         ITextComponent original = (ITextComponent)cir.getReturnValue();
         String newName = null;
         if (profile.getId().equals(mc.field_71439_g.func_110124_au()) && Settings.fakeNameEnabled && !Settings.fakeName.isEmpty()) {
            newName = Settings.fakeName;
         } else if (Settings.customPlayerNames.containsKey(realName)) {
            newName = (String)Settings.customPlayerNames.get(realName);
         }

         if (newName != null && !newName.isEmpty()) {
            if (original != null) {
               String originalText = original.func_150254_d();
               String modifiedText = this.replaceIgnoreCase(originalText, realName, newName);
               cir.setReturnValue(new TextComponentString(modifiedText));
            } else {
               cir.setReturnValue(new TextComponentString(newName));
            }
         }
      } catch (Exception var9) {
      }

   }

   private String replaceIgnoreCase(String text, String target, String replacement) {
      return text.replaceAll("(?i)" + Pattern.quote(target), replacement);
   }
}
