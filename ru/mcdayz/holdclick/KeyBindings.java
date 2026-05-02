package ru.mcdayz.holdclick;

import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.fml.client.registry.ClientRegistry;

public class KeyBindings {
   public static final String CATEGORY = "McDayZ Mod";
   public static KeyBinding openGui;
   public static KeyBinding awpMacro;
   public static KeyBinding quickStairsJungle;
   public static KeyBinding quickStairsSandstone;
   public static KeyBinding macroTimingsGui;

   public static void register() {
      openGui = new KeyBinding("Открыть GUI", 54, "McDayZ Mod");
      ClientRegistry.registerKeyBinding(openGui);
      awpMacro = new KeyBinding("AWP Макрос", 29, "McDayZ Mod");
      ClientRegistry.registerKeyBinding(awpMacro);
      quickStairsJungle = new KeyBinding("QuickStairs: Jungle", 19, "McDayZ Mod");
      ClientRegistry.registerKeyBinding(quickStairsJungle);
      quickStairsSandstone = new KeyBinding("QuickStairs: Sandstone", 48, "McDayZ Mod");
      ClientRegistry.registerKeyBinding(quickStairsSandstone);
      macroTimingsGui = new KeyBinding("Настройка таймингов макросов", 50, "McDayZ Mod");
      ClientRegistry.registerKeyBinding(macroTimingsGui);
   }
}
