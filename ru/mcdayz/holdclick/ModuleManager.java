package ru.mcdayz.holdclick;

import java.util.ArrayList;
import java.util.List;
import net.minecraftforge.common.MinecraftForge;

public class ModuleManager {
   private static final List<Object> registeredModules = new ArrayList();

   public static void registerModule(Object module) {
      MinecraftForge.EVENT_BUS.register(module);
      registeredModules.add(module);
   }

   public static void registerModules(Object... modules) {
      for(Object module : modules) {
         registerModule(module);
      }

   }

   public static List<Object> getRegisteredModules() {
      return new ArrayList(registeredModules);
   }

   public static int getModuleCount() {
      return registeredModules.size();
   }
}
