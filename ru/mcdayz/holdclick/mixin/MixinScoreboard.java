package ru.mcdayz.holdclick.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.scoreboard.Scoreboard;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import ru.mcdayz.holdclick.Settings;

@Mixin({Scoreboard.class})
public abstract class MixinScoreboard {
   @ModifyVariable(
      method = {"getPlayersTeam"},
      at = @At("HEAD"),
      argsOnly = true
   )
   private String modifyPlayerName(String username) {
      try {
         Minecraft mc = Minecraft.func_71410_x();
         if (mc == null || mc.field_71439_g == null) {
            return username;
         }

         String realName = mc.field_71439_g.func_70005_c_();
         if (username.equals(realName) && Settings.fakeNameEnabled && !Settings.fakeName.isEmpty()) {
            return Settings.fakeName;
         }

         if (Settings.customPlayerNames.containsKey(username)) {
            String customName = (String)Settings.customPlayerNames.get(username);
            if (customName != null && !customName.isEmpty()) {
               return customName;
            }
         }
      } catch (Exception var5) {
      }

      return username;
   }
}
