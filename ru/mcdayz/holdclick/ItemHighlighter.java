package ru.mcdayz.holdclick;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.inventory.Slot;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

@Mod(
   modid = "itemhighlighter",
   name = "Chest-Only Highlighter",
   version = "1.4",
   acceptedMinecraftVersions = "[1.12.2]"
)
public class ItemHighlighter {
   private static Configuration config;
   private static final Map<String, Integer> itemColors = new HashMap();
   private static final int[] COLORS = new int[]{-65536, -16711936, -16733441, -10496, -1};

   @EventHandler
   public void preInit(FMLPreInitializationEvent event) {
      config = new Configuration(event.getSuggestedConfigurationFile());
      this.loadConfig();
   }

   @EventHandler
   public void init(FMLInitializationEvent event) {
      MinecraftForge.EVENT_BUS.register(this);
   }

   @SubscribeEvent
   public void onMouseClick(GuiScreenEvent.MouseInputEvent.Pre event) {
      if (Mouse.getEventButton() == 0 && Mouse.getEventButtonState() && Keyboard.isKeyDown(56) && event.getGui() instanceof GuiContainer) {
         GuiContainer gui = (GuiContainer)event.getGui();
         Slot slot = gui.getSlotUnderMouse();
         if (slot != null && slot.func_75216_d()) {
            String itemID = slot.func_75211_c().func_77973_b().getRegistryName().toString();
            this.cycleColor(itemID);
            this.saveConfig();
            event.setCanceled(true);
         }
      }

   }

   @SubscribeEvent
   public void onRenderGui(GuiScreenEvent.DrawScreenEvent.Post event) {
      if (event.getGui() instanceof GuiContainer) {
         if (event.getGui() instanceof GuiInventory) {
            return;
         }

         GuiContainer gui = (GuiContainer)event.getGui();

         for(Slot slot : gui.field_147002_h.field_75151_b) {
            if (slot.func_75216_d()) {
               String itemID = slot.func_75211_c().func_77973_b().getRegistryName().toString();
               if (itemColors.containsKey(itemID)) {
                  this.drawOutline(gui.getGuiLeft() + slot.field_75223_e, gui.getGuiTop() + slot.field_75221_f, (Integer)itemColors.get(itemID));
               }
            }
         }
      }

   }

   private void cycleColor(String itemID) {
      if (!itemColors.containsKey(itemID)) {
         itemColors.put(itemID, COLORS[0]);
      } else {
         int currentColor = (Integer)itemColors.get(itemID);
         int nextIndex = -1;

         for(int i = 0; i < COLORS.length; ++i) {
            if (COLORS[i] == currentColor) {
               nextIndex = i + 1;
               break;
            }
         }

         if (nextIndex >= COLORS.length) {
            itemColors.remove(itemID);
         } else {
            itemColors.put(itemID, COLORS[nextIndex]);
         }
      }

   }

   private void drawOutline(int x, int y, int color) {
      Gui.func_73734_a(x, y, x + 16, y + 1, color);
      Gui.func_73734_a(x, y + 15, x + 16, y + 16, color);
      Gui.func_73734_a(x, y, x + 1, y + 16, color);
      Gui.func_73734_a(x + 15, y, x + 16, y + 16, color);
   }

   private void loadConfig() {
      config.load();
      String[] data = config.getStringList("HighlightedData", "General", new String[0], "id;color");

      for(String s : data) {
         String[] split = s.split(";");
         if (split.length == 2) {
            itemColors.put(split[0], Integer.parseInt(split[1]));
         }
      }

   }

   private void saveConfig() {
      String[] data = new String[itemColors.size()];
      int i = 0;

      for(Map.Entry<String, Integer> entry : itemColors.entrySet()) {
         data[i++] = (String)entry.getKey() + ";" + entry.getValue();
      }

      config.get("General", "HighlightedData", new String[0]).set(data);
      config.save();
   }
}
