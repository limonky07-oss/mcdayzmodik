package ru.mcdayz.holdclick;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.Mod.Instance;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(
   modid = "brightnametags",
   name = "Bright Nametags",
   version = "2.0.0",
   clientSideOnly = true,
   acceptedMinecraftVersions = "[1.12.2]"
)
public class BrightNametags {
   public static final String MODID = "brightnametags";
   public static final Logger LOGGER = LogManager.getLogger("BrightNametags");
   public static boolean seeThroughBlocks = true;
   public static double renderDistance = (double)64.0F;
   public static float nametagScale = 1.0F;
   public static boolean showArmor = true;
   public static boolean showEnchants = true;
   public static boolean showHeldItem = true;
   public static boolean showHP = true;
   @Instance("brightnametags")
   public static BrightNametags instance;

   @EventHandler
   public void preInit(FMLPreInitializationEvent event) {
      Configuration config = new Configuration(event.getSuggestedConfigurationFile());

      try {
         config.load();
         seeThroughBlocks = config.getBoolean("seeThroughBlocks", "general", true, "Render through blocks");
         renderDistance = (double)config.getFloat("renderDistance", "general", 64.0F, 8.0F, 256.0F, "Max render distance");
         nametagScale = config.getFloat("nametagScale", "general", 1.0F, 0.3F, 3.0F, "Nametag scale");
         showArmor = config.getBoolean("showArmor", "general", true, "Show armor items");
         showEnchants = config.getBoolean("showEnchants", "general", true, "Show enchantments");
         showHeldItem = config.getBoolean("showHeldItem", "general", true, "Show held item");
         showHP = config.getBoolean("showHP", "general", true, "Show HP");
      } catch (Exception e) {
         LOGGER.error("Config error", e);
      } finally {
         if (config.hasChanged()) {
            config.save();
         }

      }

   }

   @EventHandler
   public void init(FMLInitializationEvent event) {
      MinecraftForge.EVENT_BUS.register(new NametagRenderer());
      LOGGER.info("BrightNametags v2.0 loaded!");
   }
}
