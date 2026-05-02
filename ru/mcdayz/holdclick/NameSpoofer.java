package ru.mcdayz.holdclick;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;

@Mod(
   modid = "namespoofer",
   name = "Name Spoofer",
   version = "2.1",
   acceptedMinecraftVersions = "[1.12.2]"
)
public class NameSpoofer {
   public static final String OLD_NAME = "ALex73RUS";
   public static final String NEW_NAME = "Mr_imperator";

   @EventHandler
   public void init(FMLInitializationEvent event) {
   }
}
