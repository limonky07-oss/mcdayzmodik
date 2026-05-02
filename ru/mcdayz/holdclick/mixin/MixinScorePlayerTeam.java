package ru.mcdayz.holdclick.mixin;

import java.util.regex.Pattern;
import net.minecraft.client.Minecraft;
import net.minecraft.scoreboard.ScorePlayerTeam;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import ru.mcdayz.holdclick.Settings;

@Mixin({ScorePlayerTeam.class})
public abstract class MixinScorePlayerTeam {
   @ModifyVariable(
      method = {"formatPlayerName(Lnet/minecraft/scoreboard/Team;Ljava/lang/String;)Ljava/lang/String;"},
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0
   )
   private static String modifyPlayerNameInTeam(String playerName) {
      try {
         Minecraft mc = Minecraft.func_71410_x();
         if (mc == null || mc.field_71439_g == null) {
            return playerName;
         }

         String realName = mc.field_71439_g.func_70005_c_();
         if (Settings.fakeNameEnabled && !Settings.fakeName.isEmpty() && playerName.toLowerCase().contains(realName.toLowerCase())) {
            return replaceIgnoreCase(playerName, realName, Settings.fakeName);
         }

         for(String name : Settings.customPlayerNames.keySet()) {
            String customName = (String)Settings.customPlayerNames.get(name);
            if (customName != null && !customName.isEmpty() && playerName.toLowerCase().contains(name.toLowerCase())) {
               return replaceIgnoreCase(playerName, name, customName);
            }
         }
      } catch (Exception var6) {
      }

      return playerName;
   }

   private static String replaceIgnoreCase(String text, String target, String replacement) {
      return text.replaceAll("(?i)" + Pattern.quote(target), replacement);
   }
}
