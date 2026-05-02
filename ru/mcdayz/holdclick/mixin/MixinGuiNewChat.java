package ru.mcdayz.holdclick.mixin;

import java.util.regex.Pattern;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiNewChat;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import ru.mcdayz.holdclick.Settings;

@Mixin({GuiNewChat.class})
public abstract class MixinGuiNewChat {
   @ModifyVariable(
      method = {"printChatMessageWithOptionalDeletion"},
      at = @At("HEAD"),
      argsOnly = true
   )
   private ITextComponent modifyChatMessage(ITextComponent chatComponent) {
      try {
         Minecraft mc = Minecraft.func_71410_x();
         if (mc == null || mc.field_71439_g == null || chatComponent == null) {
            return chatComponent;
         }

         String text = chatComponent.func_150254_d();
         String realName = mc.field_71439_g.func_70005_c_();
         boolean modified = false;
         if (Settings.fakeNameEnabled && !Settings.fakeName.isEmpty()) {
            String lowerText = text.toLowerCase();
            String lowerRealName = realName.toLowerCase();
            if (lowerText.contains(lowerRealName)) {
               text = this.replaceIgnoreCase(text, realName, Settings.fakeName);
               modified = true;
            }
         }

         for(String playerName : Settings.customPlayerNames.keySet()) {
            String customName = (String)Settings.customPlayerNames.get(playerName);
            if (customName != null && !customName.isEmpty()) {
               String lowerText = text.toLowerCase();
               String lowerPlayerName = playerName.toLowerCase();
               if (lowerText.contains(lowerPlayerName)) {
                  text = this.replaceIgnoreCase(text, playerName, customName);
                  modified = true;
               }
            }
         }

         if (modified) {
            return new TextComponentString(text);
         }
      } catch (Exception var11) {
      }

      return chatComponent;
   }

   private String replaceIgnoreCase(String text, String target, String replacement) {
      return text.replaceAll("(?i)" + Pattern.quote(target), replacement);
   }
}
