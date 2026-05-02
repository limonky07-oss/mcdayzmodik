package ru.mcdayz.holdclick.mixin;

import java.util.regex.Pattern;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiIngame;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import ru.mcdayz.holdclick.Settings;

@Mixin({GuiIngame.class})
public abstract class MixinGuiIngame {
   @ModifyVariable(
      method = {"renderScoreboard"},
      at = @At(
   value = "INVOKE",
   target = "Lnet/minecraft/scoreboard/ScorePlayerTeam;formatPlayerName(Lnet/minecraft/scoreboard/Team;Ljava/lang/String;)Ljava/lang/String;"
),
      ordinal = 0
   )
   private String modifyScoreboardName(String playerName) {
      try {
         Minecraft mc = Minecraft.func_71410_x();
         if (mc == null || mc.field_71439_g == null) {
            return playerName;
         }

         String realName = mc.field_71439_g.func_70005_c_();
         if (Settings.fakeNameEnabled && !Settings.fakeName.isEmpty() && playerName.toLowerCase().contains(realName.toLowerCase())) {
            return this.replaceIgnoreCase(playerName, realName, Settings.fakeName);
         }

         for(String name : Settings.customPlayerNames.keySet()) {
            String customName = (String)Settings.customPlayerNames.get(name);
            if (customName != null && !customName.isEmpty() && playerName.toLowerCase().contains(name.toLowerCase())) {
               return this.replaceIgnoreCase(playerName, name, customName);
            }
         }
      } catch (Exception var7) {
      }

      return playerName;
   }

   private String replaceIgnoreCase(String text, String target, String replacement) {
      return text.replaceAll("(?i)" + Pattern.quote(target), replacement);
   }
}
