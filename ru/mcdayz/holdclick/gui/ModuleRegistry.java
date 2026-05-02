package ru.mcdayz.holdclick.gui;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import ru.mcdayz.holdclick.GuiChangeNick;
import ru.mcdayz.holdclick.GuiPlayerNicks;
import ru.mcdayz.holdclick.Settings;

public class ModuleRegistry {
   private static final List<Module> modules = new ArrayList();

   private static void registerModule(Category category, String name, Supplier<Boolean> getter, Consumer<Boolean> setter) {
      Module module = new Module(name, getter, setter);
      modules.add(module);
   }

   public static List<Module> getModulesByCategory(Category category) {
      return (List)modules.stream().filter((m) -> {
         switch (m.getName()) {
            case "HoldClick":
               return category == Category.COMBAT;
            case "FlySpeed":
            case "AutoSprint":
            case "InventoryWalk":
               return category == Category.MOVEMENT;
            case "Nametags":
            case "Health Display":
            case "Rainbow Hitbox":
            case "Hitbox Eggs":
            case "HitMarker":
            case "Killstreak":
               return category == Category.RENDER;
            case "Скрыть таб":
            case "Скрыть табло":
            case "Фейк ник":
            case "Фон чата":
               return category == Category.PLAYER;
            case "Freecam":
            case "ChestStealer":
               return category == Category.MISC;
            default:
               return false;
         }
      }).collect(Collectors.toList());
   }

   public static List<Module> getAllModules() {
      return modules;
   }

   static {
      registerModule(Category.COMBAT, "HoldClick", () -> Settings.holdclickEnabled, (v) -> Settings.holdclickEnabled = v);
      Module holdClickModule = (Module)modules.get(modules.size() - 1);
      holdClickModule.addSetting(new SliderSetting("CPS", 1.0F, 20.0F, 0.5F, () -> Settings.currentCPS, (v) -> Settings.currentCPS = v));
      holdClickModule.addSetting(new SliderSetting("Dig Spam", 1.0F, 10.0F, 1.0F, () -> Settings.digSpamCount, (v) -> Settings.digSpamCount = v));
      registerModule(Category.MOVEMENT, "FlySpeed", () -> Settings.flySpeedEnabled, (v) -> Settings.flySpeedEnabled = v);
      registerModule(Category.MOVEMENT, "AutoSprint", () -> Settings.autoSprintEnabled, (v) -> Settings.autoSprintEnabled = v);
      registerModule(Category.MOVEMENT, "InventoryWalk", () -> Settings.inventoryWalkEnabled, (v) -> Settings.inventoryWalkEnabled = v);
      registerModule(Category.RENDER, "Nametags", () -> Settings.nametagsEnabled, (v) -> Settings.nametagsEnabled = v);
      registerModule(Category.RENDER, "Health Display", () -> Settings.healthDisplayEnabled, (v) -> Settings.healthDisplayEnabled = v);
      registerModule(Category.RENDER, "Rainbow Hitbox", () -> Settings.rainbowHitboxEnabled, (v) -> Settings.rainbowHitboxEnabled = v);
      registerModule(Category.RENDER, "Hitbox Eggs", () -> Settings.hitboxEggsEnabled, (v) -> Settings.hitboxEggsEnabled = v);
      registerModule(Category.RENDER, "HitMarker", () -> Settings.hitMarkerEnabled, (v) -> Settings.hitMarkerEnabled = v);
      registerModule(Category.RENDER, "Killstreak", () -> Settings.showKillstreak, (v) -> Settings.showKillstreak = v);
      registerModule(Category.PLAYER, "Скрыть таб", () -> Settings.hideTabEnabled, (v) -> Settings.hideTabEnabled = v);
      registerModule(Category.PLAYER, "Скрыть табло", () -> Settings.hideScoreboardEnabled, (v) -> Settings.hideScoreboardEnabled = v);
      registerModule(Category.PLAYER, "Фейк ник", () -> Settings.fakeNameEnabled, (v) -> Settings.fakeNameEnabled = v);
      Module fakeNameModule = (Module)modules.get(modules.size() - 1);
      fakeNameModule.addSetting(new ButtonSetting("Изменить ник", () -> Minecraft.func_71410_x().func_147108_a(new GuiChangeNick((GuiScreen)null))));
      fakeNameModule.addSetting(new ButtonSetting("Ники игроков", () -> Minecraft.func_71410_x().func_147108_a(new GuiPlayerNicks((GuiScreen)null))));
      registerModule(Category.PLAYER, "Фон чата", () -> Settings.chatBackgroundEnabled, (v) -> Settings.chatBackgroundEnabled = v);
      registerModule(Category.MISC, "Freecam", () -> Settings.freecamEnabled, (v) -> Settings.freecamEnabled = v);
      Module freecamModule = (Module)modules.get(modules.size() - 1);
      freecamModule.addSetting(new SliderSetting("Speed", 1.0F, 100.0F, 1.0F, () -> (float)Settings.freecamSpeed, (v) -> Settings.freecamSpeed = v.intValue()));
      registerModule(Category.MISC, "ChestStealer", () -> Settings.chestStealerEnabled, (v) -> Settings.chestStealerEnabled = v);
      Module chestStealerModule = (Module)modules.get(modules.size() - 1);
      chestStealerModule.addSetting(new SliderSetting("Delay", 0.0F, 500.0F, 10.0F, () -> (float)Settings.chestStealerDelay, (v) -> Settings.chestStealerDelay = v.intValue()));
   }
}
