package ru.mcdayz.holdclick.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.ITextComponent.Serializer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import ru.mcdayz.holdclick.Settings;

@Mixin({GuiChat.class})
public abstract class MixinGuiChat {
   @ModifyVariable(
      method = {"setChatLine"},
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
         if (text.contains("Труп игрока")) {
            return Serializer.func_150699_a("{\"text\":\"\"}");
         }

         String realName = mc.field_71439_g.func_70005_c_();
         if (Settings.fakeNameEnabled && !Settings.fakeName.isEmpty()) {
            text = text.replace(realName, Settings.fakeName);
         }

         for(String playerName : Settings.customPlayerNames.keySet()) {
            String customName = (String)Settings.customPlayerNames.get(playerName);
            if (customName != null && !customName.isEmpty()) {
               text = text.replace(playerName, customName);
            }
         }

         if (!text.equals(chatComponent.func_150254_d())) {
            return Serializer.func_150699_a(Serializer.func_150696_a(chatComponent).replace(chatComponent.func_150254_d(), text));
         }
      } catch (Exception var8) {
      }

      return chatComponent;
   }
}
