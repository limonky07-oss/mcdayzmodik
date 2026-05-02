package ru.mcdayz.holdclick;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Config {
   private static final Gson GSON = (new GsonBuilder()).setPrettyPrinting().create();
   private static File configFile;

   public static void init(File path) {
      configFile = new File(path, "mcdayz_industrial.json");
      load();
   }

   public static void save() {
      try {
         FileWriter writer = new FileWriter(configFile);
         Throwable var1 = null;

         try {
            JsonObject json = new JsonObject();
            json.addProperty("holdclickEnabled", Settings.holdclickEnabled);
            json.addProperty("currentCPS", Settings.currentCPS);
            json.addProperty("digSpamCount", Settings.digSpamCount);
            json.addProperty("scannerScale", Settings.scannerScale);
            json.addProperty("scannerHeight", Settings.scannerHeight);
            json.addProperty("scannerSide", Settings.scannerSide);
            json.addProperty("scannerKey", Settings.scannerKey);
            json.addProperty("healingScale", Settings.healingScale);
            json.addProperty("healingHeight", Settings.healingHeight);
            json.addProperty("healingSide", Settings.healingSide);
            json.addProperty("healingSpacing", Settings.healingSpacing);
            json.addProperty("healingKey", Settings.healingKey);
            json.addProperty("nametagsEnabled", Settings.nametagsEnabled);
            json.addProperty("healthDisplayEnabled", Settings.healthDisplayEnabled);
            json.addProperty("rainbowHitboxEnabled", Settings.rainbowHitboxEnabled);
            json.addProperty("hitboxEggsEnabled", Settings.hitboxEggsEnabled);
            json.addProperty("hitMarkerEnabled", Settings.hitMarkerEnabled);
            json.addProperty("hitMarkerStyle", Settings.hitMarkerStyle);
            json.addProperty("hitMarkerR", Settings.hitMarkerR);
            json.addProperty("hitMarkerG", Settings.hitMarkerG);
            json.addProperty("hitMarkerB", Settings.hitMarkerB);
            json.addProperty("showKillstreak", Settings.showKillstreak);
            json.addProperty("predictEnabled", Settings.predictEnabled);
            json.addProperty("bulletSpeed", Settings.bulletSpeed);
            json.addProperty("predictRadius", Settings.predictRadius);
            json.addProperty("playerAlertEnabled", Settings.playerAlertEnabled);
            json.addProperty("alertDistance", Settings.alertDistance);
            json.addProperty("espBoxEnabled", Settings.espBoxEnabled);
            json.addProperty("espHue", Settings.espHue);
            json.addProperty("espSaturation", Settings.espSaturation);
            json.addProperty("espBrightness", Settings.espBrightness);
            json.addProperty("espAlpha", Settings.espAlpha);
            json.addProperty("hideTabEnabled", Settings.hideTabEnabled);
            json.addProperty("hideScoreboardEnabled", Settings.hideScoreboardEnabled);
            json.addProperty("fakeNameEnabled", Settings.fakeNameEnabled);
            json.addProperty("fakeName", Settings.fakeName);
            json.addProperty("chatBackgroundEnabled", Settings.chatBackgroundEnabled);
            JsonObject customNicks = new JsonObject();

            for(Map.Entry<String, String> entry : Settings.customPlayerNames.entrySet()) {
               customNicks.addProperty((String)entry.getKey(), (String)entry.getValue());
            }

            json.add("customPlayerNames", customNicks);
            json.addProperty("autoSortEnabled", Settings.autoSortEnabled);
            JsonObject sortRules = new JsonObject();

            for(Map.Entry<String, Integer> entry : Settings.sortRules.entrySet()) {
               sortRules.addProperty((String)entry.getKey(), (Number)entry.getValue());
            }

            json.add("sortRules", sortRules);
            json.addProperty("chestSortEnabled", Settings.chestSortEnabled);
            json.addProperty("chestSortStartRow", Settings.chestSortStartRow);
            json.addProperty("chestSortSpacing", Settings.chestSortSpacing);
            json.addProperty("chestSortDelay", Settings.chestSortDelay);
            JsonObject chestGroups = new JsonObject();

            for(Map.Entry<String, List<String>> entry : Settings.chestSortGroups.entrySet()) {
               JsonArray items = new JsonArray();

               for(String item : (List)entry.getValue()) {
                  items.add(new JsonPrimitive(item));
               }

               chestGroups.add((String)entry.getKey(), items);
            }

            json.add("chestSortGroups", chestGroups);
            JsonObject groupOrder = new JsonObject();

            for(Map.Entry<String, Integer> entry : Settings.chestGroupOrder.entrySet()) {
               groupOrder.addProperty((String)entry.getKey(), (Number)entry.getValue());
            }

            json.add("chestGroupOrder", groupOrder);
            json.addProperty("fullbrightEnabled", Settings.fullbrightEnabled);
            json.addProperty("autoSprintEnabled", Settings.autoSprintEnabled);
            json.addProperty("noFallEnabled", Settings.noFallEnabled);
            json.addProperty("velocityEnabled", Settings.velocityEnabled);
            json.addProperty("velocityPercent", Settings.velocityPercent);
            json.addProperty("stepEnabled", Settings.stepEnabled);
            json.addProperty("stepHeight", Settings.stepHeight);
            json.addProperty("inventoryMoveEnabled", Settings.inventoryMoveEnabled);
            json.addProperty("fastPlaceEnabled", Settings.fastPlaceEnabled);
            json.addProperty("antiAFKEnabled", Settings.antiAFKEnabled);
            json.addProperty("zoomKey", Settings.zoomKey);
            json.addProperty("zoomLevel", Settings.zoomLevel);
            json.addProperty("showFPS", Settings.showFPS);
            json.addProperty("showCoords", Settings.showCoords);
            json.addProperty("showSpeed", Settings.showSpeed);
            json.addProperty("showPing", Settings.showPing);
            json.addProperty("autoRespawnEnabled", Settings.autoRespawnEnabled);
            json.addProperty("autoRespawnDelay", Settings.autoRespawnDelay);
            json.addProperty("chestESPEnabled", Settings.chestESPEnabled);
            json.addProperty("tracersEnabled", Settings.tracersEnabled);
            json.addProperty("tracerWidth", Settings.tracerWidth);
            json.addProperty("tracerAlpha", Settings.tracerAlpha);
            json.addProperty("xrayEnabled", Settings.xrayEnabled);
            json.addProperty("killauraEnabled", Settings.killauraEnabled);
            json.addProperty("killauraRange", Settings.killauraRange);
            json.addProperty("killauraCPS", Settings.killauraCPS);
            json.addProperty("killauraPlayers", Settings.killauraPlayers);
            json.addProperty("killauraRotate", Settings.killauraRotate);
            json.addProperty("flySpeedEnabled", Settings.flySpeedEnabled);
            json.addProperty("flySpeedMultiplier", Settings.flySpeedMultiplier);
            json.addProperty("flyBypassMode", Settings.flyBypassMode);
            json.addProperty("macroDebugEnabled", Settings.macroDebugEnabled);
            json.addProperty("macroDebugConsole", Settings.macroDebugConsole);
            json.addProperty("awpMacroSlotFrom", Settings.awpMacroSlotFrom);
            json.addProperty("awpMacroSlotTo", Settings.awpMacroSlotTo);
            json.addProperty("quickStairsSlot1", Settings.quickStairsSlot1);
            json.addProperty("quickStairsSlot2", Settings.quickStairsSlot2);
            json.addProperty("quickStairsSlot3", Settings.quickStairsSlot3);
            json.addProperty("quickStairsReturnSlot", Settings.quickStairsReturnSlot);
            json.addProperty("awpForceSlot0Ticks", Settings.awpForceSlot0Ticks);
            json.addProperty("awpScopeTicks", Settings.awpScopeTicks);
            json.addProperty("awpShootTicks", Settings.awpShootTicks);
            json.addProperty("awpForceSlot2Ticks", Settings.awpForceSlot2Ticks);
            json.addProperty("awpMaxForceAttempts", Settings.awpMaxForceAttempts);
            json.addProperty("awpMinActivationDelayMs", Settings.awpMinActivationDelayMs);
            json.addProperty("awpSafeMode", Settings.awpSafeMode);
            json.addProperty("awpScopePackets", Settings.awpScopePackets);
            json.addProperty("awpShootPackets", Settings.awpShootPackets);
            json.addProperty("awpSlotChangePackets", Settings.awpSlotChangePackets);
            json.addProperty("awpRandomizeTimings", Settings.awpRandomizeTimings);
            json.addProperty("quickStairsSwapWaitTicks", Settings.quickStairsSwapWaitTicks);
            json.addProperty("quickStairsPreUseTicks", Settings.quickStairsPreUseTicks);
            json.addProperty("quickStairsUseTicks", Settings.quickStairsUseTicks);
            json.addProperty("quickStairsPostUseTicks", Settings.quickStairsPostUseTicks);
            json.addProperty("quickStairsSwapBackTicks", Settings.quickStairsSwapBackTicks);
            json.addProperty("quickStairsSwapBackMaxAttempts", Settings.quickStairsSwapBackMaxAttempts);
            json.addProperty("quickStairsSafeMode", Settings.quickStairsSafeMode);
            json.addProperty("quickStairsUsePackets", Settings.quickStairsUsePackets);
            json.addProperty("quickStairsRandomizeTimings", Settings.quickStairsRandomizeTimings);
            json.addProperty("autoSprintEnabled", Settings.autoSprintEnabled);
            json.addProperty("inventoryWalkEnabled", Settings.inventoryWalkEnabled);
            json.addProperty("inventoryWalkStrict", Settings.inventoryWalkStrict);
            json.addProperty("freecamEnabled", Settings.freecamEnabled);
            json.addProperty("freecamSpeed", Settings.freecamSpeed);
            json.addProperty("freecamCancelPackets", Settings.freecamCancelPackets);
            json.addProperty("chestStealerEnabled", Settings.chestStealerEnabled);
            json.addProperty("chestStealerDelay", Settings.chestStealerDelay);
            GSON.toJson(json, writer);
         } catch (Throwable var19) {
            var1 = var19;
            throw var19;
         } finally {
            if (writer != null) {
               if (var1 != null) {
                  try {
                     writer.close();
                  } catch (Throwable var18) {
                     var1.addSuppressed(var18);
                  }
               } else {
                  writer.close();
               }
            }

         }
      } catch (Exception e) {
         e.printStackTrace();
      }

   }

   public static void load() {
      if (!configFile.exists()) {
         save();
      } else {
         try {
            FileReader reader = new FileReader(configFile);
            Throwable var1 = null;

            try {
               JsonObject json = (JsonObject)GSON.fromJson(reader, JsonObject.class);
               if (json.has("holdclickEnabled")) {
                  Settings.holdclickEnabled = json.get("holdclickEnabled").getAsBoolean();
               }

               if (json.has("currentCPS")) {
                  Settings.currentCPS = json.get("currentCPS").getAsFloat();
               }

               if (json.has("digSpamCount")) {
                  Settings.digSpamCount = json.get("digSpamCount").getAsFloat();
               }

               if (json.has("predictEnabled")) {
                  Settings.predictEnabled = json.get("predictEnabled").getAsBoolean();
               }

               if (json.has("nametagsEnabled")) {
                  Settings.nametagsEnabled = json.get("nametagsEnabled").getAsBoolean();
               }

               if (json.has("healthDisplayEnabled")) {
                  Settings.healthDisplayEnabled = json.get("healthDisplayEnabled").getAsBoolean();
               }

               if (json.has("rainbowHitboxEnabled")) {
                  Settings.rainbowHitboxEnabled = json.get("rainbowHitboxEnabled").getAsBoolean();
               }

               if (json.has("hitboxEggsEnabled")) {
                  Settings.hitboxEggsEnabled = json.get("hitboxEggsEnabled").getAsBoolean();
               }

               if (json.has("hitMarkerEnabled")) {
                  Settings.hitMarkerEnabled = json.get("hitMarkerEnabled").getAsBoolean();
               }

               if (json.has("hitMarkerStyle")) {
                  Settings.hitMarkerStyle = json.get("hitMarkerStyle").getAsInt();
               }

               if (json.has("hitMarkerR")) {
                  Settings.hitMarkerR = json.get("hitMarkerR").getAsFloat();
               }

               if (json.has("hitMarkerG")) {
                  Settings.hitMarkerG = json.get("hitMarkerG").getAsFloat();
               }

               if (json.has("hitMarkerB")) {
                  Settings.hitMarkerB = json.get("hitMarkerB").getAsFloat();
               }

               if (json.has("showKillstreak")) {
                  Settings.showKillstreak = json.get("showKillstreak").getAsBoolean();
               }

               if (json.has("bulletSpeed")) {
                  Settings.bulletSpeed = json.get("bulletSpeed").getAsFloat();
               }

               if (json.has("predictRadius")) {
                  Settings.predictRadius = json.get("predictRadius").getAsFloat();
               }

               if (json.has("playerAlertEnabled")) {
                  Settings.playerAlertEnabled = json.get("playerAlertEnabled").getAsBoolean();
               }

               if (json.has("alertDistance")) {
                  Settings.alertDistance = json.get("alertDistance").getAsFloat();
               }

               if (json.has("espBoxEnabled")) {
                  Settings.espBoxEnabled = json.get("espBoxEnabled").getAsBoolean();
               }

               if (json.has("espHue")) {
                  Settings.espHue = json.get("espHue").getAsFloat();
               }

               if (json.has("espSaturation")) {
                  Settings.espSaturation = json.get("espSaturation").getAsFloat();
               }

               if (json.has("espBrightness")) {
                  Settings.espBrightness = json.get("espBrightness").getAsFloat();
               }

               if (json.has("espAlpha")) {
                  Settings.espAlpha = json.get("espAlpha").getAsFloat();
               }

               if (json.has("healingScale")) {
                  Settings.healingScale = json.get("healingScale").getAsFloat();
               }

               if (json.has("healingHeight")) {
                  Settings.healingHeight = json.get("healingHeight").getAsFloat();
               }

               if (json.has("healingSide")) {
                  Settings.healingSide = json.get("healingSide").getAsFloat();
               }

               if (json.has("healingSpacing")) {
                  Settings.healingSpacing = json.get("healingSpacing").getAsFloat();
               }

               if (json.has("healingKey")) {
                  Settings.healingKey = json.get("healingKey").getAsInt();
               }

               if (json.has("scannerScale")) {
                  Settings.scannerScale = json.get("scannerScale").getAsFloat();
               }

               if (json.has("scannerHeight")) {
                  Settings.scannerHeight = json.get("scannerHeight").getAsFloat();
               }

               if (json.has("scannerSide")) {
                  Settings.scannerSide = json.get("scannerSide").getAsFloat();
               }

               if (json.has("scannerKey")) {
                  Settings.scannerKey = json.get("scannerKey").getAsInt();
               }

               if (json.has("hideTabEnabled")) {
                  Settings.hideTabEnabled = json.get("hideTabEnabled").getAsBoolean();
               }

               if (json.has("hideScoreboardEnabled")) {
                  Settings.hideScoreboardEnabled = json.get("hideScoreboardEnabled").getAsBoolean();
               }

               if (json.has("fakeNameEnabled")) {
                  Settings.fakeNameEnabled = json.get("fakeNameEnabled").getAsBoolean();
               }

               if (json.has("fakeName")) {
                  Settings.fakeName = json.get("fakeName").getAsString();
               }

               if (json.has("chatBackgroundEnabled")) {
                  Settings.chatBackgroundEnabled = json.get("chatBackgroundEnabled").getAsBoolean();
               }

               if (json.has("customPlayerNames")) {
                  JsonObject customNicks = json.getAsJsonObject("customPlayerNames");
                  Settings.customPlayerNames.clear();

                  for(Map.Entry<String, JsonElement> entry : customNicks.entrySet()) {
                     Settings.customPlayerNames.put(entry.getKey(), ((JsonElement)entry.getValue()).getAsString());
                  }
               }

               if (json.has("autoSortEnabled")) {
                  Settings.autoSortEnabled = json.get("autoSortEnabled").getAsBoolean();
               }

               if (json.has("sortRules")) {
                  JsonObject sortRules = json.getAsJsonObject("sortRules");
                  Settings.sortRules.clear();

                  for(Map.Entry<String, JsonElement> entry : sortRules.entrySet()) {
                     Settings.sortRules.put(entry.getKey(), ((JsonElement)entry.getValue()).getAsInt());
                  }
               }

               if (json.has("chestSortEnabled")) {
                  Settings.chestSortEnabled = json.get("chestSortEnabled").getAsBoolean();
               }

               if (json.has("chestSortStartRow")) {
                  Settings.chestSortStartRow = json.get("chestSortStartRow").getAsInt();
               }

               if (json.has("chestSortSpacing")) {
                  Settings.chestSortSpacing = json.get("chestSortSpacing").getAsBoolean();
               }

               if (json.has("chestSortDelay")) {
                  Settings.chestSortDelay = json.get("chestSortDelay").getAsInt();
               }

               if (json.has("chestSortGroups")) {
                  JsonObject chestGroups = json.getAsJsonObject("chestSortGroups");
                  Settings.chestSortGroups.clear();

                  for(Map.Entry<String, JsonElement> entry : chestGroups.entrySet()) {
                     List<String> items = new ArrayList();
                     if (((JsonElement)entry.getValue()).isJsonArray()) {
                        for(JsonElement elem : ((JsonElement)entry.getValue()).getAsJsonArray()) {
                           items.add(elem.getAsString());
                        }
                     }

                     Settings.chestSortGroups.put(entry.getKey(), items);
                  }
               }

               if (json.has("chestGroupOrder")) {
                  JsonObject groupOrder = json.getAsJsonObject("chestGroupOrder");
                  Settings.chestGroupOrder.clear();

                  for(Map.Entry<String, JsonElement> entry : groupOrder.entrySet()) {
                     Settings.chestGroupOrder.put(entry.getKey(), ((JsonElement)entry.getValue()).getAsInt());
                  }
               }

               if (json.has("fullbrightEnabled")) {
                  Settings.fullbrightEnabled = json.get("fullbrightEnabled").getAsBoolean();
               }

               if (json.has("autoSprintEnabled")) {
                  Settings.autoSprintEnabled = json.get("autoSprintEnabled").getAsBoolean();
               }

               if (json.has("noFallEnabled")) {
                  Settings.noFallEnabled = json.get("noFallEnabled").getAsBoolean();
               }

               if (json.has("velocityEnabled")) {
                  Settings.velocityEnabled = json.get("velocityEnabled").getAsBoolean();
               }

               if (json.has("velocityPercent")) {
                  Settings.velocityPercent = json.get("velocityPercent").getAsFloat();
               }

               if (json.has("stepEnabled")) {
                  Settings.stepEnabled = json.get("stepEnabled").getAsBoolean();
               }

               if (json.has("stepHeight")) {
                  Settings.stepHeight = json.get("stepHeight").getAsFloat();
               }

               if (json.has("inventoryMoveEnabled")) {
                  Settings.inventoryMoveEnabled = json.get("inventoryMoveEnabled").getAsBoolean();
               }

               if (json.has("fastPlaceEnabled")) {
                  Settings.fastPlaceEnabled = json.get("fastPlaceEnabled").getAsBoolean();
               }

               if (json.has("antiAFKEnabled")) {
                  Settings.antiAFKEnabled = json.get("antiAFKEnabled").getAsBoolean();
               }

               if (json.has("zoomKey")) {
                  Settings.zoomKey = json.get("zoomKey").getAsInt();
               }

               if (json.has("zoomLevel")) {
                  Settings.zoomLevel = json.get("zoomLevel").getAsFloat();
               }

               if (json.has("showFPS")) {
                  Settings.showFPS = json.get("showFPS").getAsBoolean();
               }

               if (json.has("showCoords")) {
                  Settings.showCoords = json.get("showCoords").getAsBoolean();
               }

               if (json.has("showSpeed")) {
                  Settings.showSpeed = json.get("showSpeed").getAsBoolean();
               }

               if (json.has("showPing")) {
                  Settings.showPing = json.get("showPing").getAsBoolean();
               }

               if (json.has("autoRespawnEnabled")) {
                  Settings.autoRespawnEnabled = json.get("autoRespawnEnabled").getAsBoolean();
               }

               if (json.has("autoRespawnDelay")) {
                  Settings.autoRespawnDelay = json.get("autoRespawnDelay").getAsInt();
               }

               if (json.has("chestESPEnabled")) {
                  Settings.chestESPEnabled = json.get("chestESPEnabled").getAsBoolean();
               }

               if (json.has("tracersEnabled")) {
                  Settings.tracersEnabled = json.get("tracersEnabled").getAsBoolean();
               }

               if (json.has("tracerWidth")) {
                  Settings.tracerWidth = json.get("tracerWidth").getAsFloat();
               }

               if (json.has("tracerAlpha")) {
                  Settings.tracerAlpha = json.get("tracerAlpha").getAsFloat();
               }

               if (json.has("xrayEnabled")) {
                  Settings.xrayEnabled = json.get("xrayEnabled").getAsBoolean();
               }

               if (json.has("killauraEnabled")) {
                  Settings.killauraEnabled = json.get("killauraEnabled").getAsBoolean();
               }

               if (json.has("killauraRange")) {
                  Settings.killauraRange = json.get("killauraRange").getAsFloat();
               }

               if (json.has("killauraCPS")) {
                  Settings.killauraCPS = json.get("killauraCPS").getAsFloat();
               }

               if (json.has("killauraPlayers")) {
                  Settings.killauraPlayers = json.get("killauraPlayers").getAsBoolean();
               }

               if (json.has("killauraRotate")) {
                  Settings.killauraRotate = json.get("killauraRotate").getAsBoolean();
               }

               if (json.has("flySpeedEnabled")) {
                  Settings.flySpeedEnabled = json.get("flySpeedEnabled").getAsBoolean();
               }

               if (json.has("flySpeedMultiplier")) {
                  Settings.flySpeedMultiplier = json.get("flySpeedMultiplier").getAsFloat();
               }

               if (json.has("flyBypassMode")) {
                  Settings.flyBypassMode = json.get("flyBypassMode").getAsInt();
               }

               if (json.has("macroDebugEnabled")) {
                  Settings.macroDebugEnabled = json.get("macroDebugEnabled").getAsBoolean();
               }

               if (json.has("macroDebugConsole")) {
                  Settings.macroDebugConsole = json.get("macroDebugConsole").getAsBoolean();
               }

               if (json.has("awpMacroSlotFrom")) {
                  Settings.awpMacroSlotFrom = json.get("awpMacroSlotFrom").getAsInt();
               }

               if (json.has("awpMacroSlotTo")) {
                  Settings.awpMacroSlotTo = json.get("awpMacroSlotTo").getAsInt();
               }

               if (json.has("quickStairsSlot1")) {
                  Settings.quickStairsSlot1 = json.get("quickStairsSlot1").getAsInt();
               }

               if (json.has("quickStairsSlot2")) {
                  Settings.quickStairsSlot2 = json.get("quickStairsSlot2").getAsInt();
               }

               if (json.has("quickStairsSlot3")) {
                  Settings.quickStairsSlot3 = json.get("quickStairsSlot3").getAsInt();
               }

               if (json.has("quickStairsReturnSlot")) {
                  Settings.quickStairsReturnSlot = json.get("quickStairsReturnSlot").getAsInt();
               }

               if (json.has("awpForceSlot0Ticks")) {
                  Settings.awpForceSlot0Ticks = json.get("awpForceSlot0Ticks").getAsInt();
               }

               if (json.has("awpScopeTicks")) {
                  Settings.awpScopeTicks = json.get("awpScopeTicks").getAsInt();
               }

               if (json.has("awpShootTicks")) {
                  Settings.awpShootTicks = json.get("awpShootTicks").getAsInt();
               }

               if (json.has("awpForceSlot2Ticks")) {
                  Settings.awpForceSlot2Ticks = json.get("awpForceSlot2Ticks").getAsInt();
               }

               if (json.has("awpMaxForceAttempts")) {
                  Settings.awpMaxForceAttempts = json.get("awpMaxForceAttempts").getAsInt();
               }

               if (json.has("awpMinActivationDelayMs")) {
                  Settings.awpMinActivationDelayMs = json.get("awpMinActivationDelayMs").getAsLong();
               }

               if (json.has("awpSafeMode")) {
                  Settings.awpSafeMode = json.get("awpSafeMode").getAsBoolean();
               }

               if (json.has("awpScopePackets")) {
                  Settings.awpScopePackets = json.get("awpScopePackets").getAsInt();
               }

               if (json.has("awpShootPackets")) {
                  Settings.awpShootPackets = json.get("awpShootPackets").getAsInt();
               }

               if (json.has("awpSlotChangePackets")) {
                  Settings.awpSlotChangePackets = json.get("awpSlotChangePackets").getAsInt();
               }

               if (json.has("awpRandomizeTimings")) {
                  Settings.awpRandomizeTimings = json.get("awpRandomizeTimings").getAsBoolean();
               }

               if (json.has("quickStairsSwapWaitTicks")) {
                  Settings.quickStairsSwapWaitTicks = json.get("quickStairsSwapWaitTicks").getAsInt();
               }

               if (json.has("quickStairsPreUseTicks")) {
                  Settings.quickStairsPreUseTicks = json.get("quickStairsPreUseTicks").getAsInt();
               }

               if (json.has("quickStairsUseTicks")) {
                  Settings.quickStairsUseTicks = json.get("quickStairsUseTicks").getAsInt();
               }

               if (json.has("quickStairsPostUseTicks")) {
                  Settings.quickStairsPostUseTicks = json.get("quickStairsPostUseTicks").getAsInt();
               }

               if (json.has("quickStairsSwapBackTicks")) {
                  Settings.quickStairsSwapBackTicks = json.get("quickStairsSwapBackTicks").getAsInt();
               }

               if (json.has("quickStairsSwapBackMaxAttempts")) {
                  Settings.quickStairsSwapBackMaxAttempts = json.get("quickStairsSwapBackMaxAttempts").getAsInt();
               }

               if (json.has("quickStairsSafeMode")) {
                  Settings.quickStairsSafeMode = json.get("quickStairsSafeMode").getAsBoolean();
               }

               if (json.has("quickStairsUsePackets")) {
                  Settings.quickStairsUsePackets = json.get("quickStairsUsePackets").getAsInt();
               }

               if (json.has("quickStairsRandomizeTimings")) {
                  Settings.quickStairsRandomizeTimings = json.get("quickStairsRandomizeTimings").getAsBoolean();
               }

               if (json.has("autoSprintEnabled")) {
                  Settings.autoSprintEnabled = json.get("autoSprintEnabled").getAsBoolean();
               }

               if (json.has("inventoryWalkEnabled")) {
                  Settings.inventoryWalkEnabled = json.get("inventoryWalkEnabled").getAsBoolean();
               }

               if (json.has("inventoryWalkStrict")) {
                  Settings.inventoryWalkStrict = json.get("inventoryWalkStrict").getAsBoolean();
               }

               if (json.has("freecamEnabled")) {
                  Settings.freecamEnabled = json.get("freecamEnabled").getAsBoolean();
               }

               if (json.has("freecamSpeed")) {
                  Settings.freecamSpeed = json.get("freecamSpeed").getAsInt();
               }

               if (json.has("freecamCancelPackets")) {
                  Settings.freecamCancelPackets = json.get("freecamCancelPackets").getAsBoolean();
               }

               if (json.has("chestStealerEnabled")) {
                  Settings.chestStealerEnabled = json.get("chestStealerEnabled").getAsBoolean();
               }

               if (json.has("chestStealerDelay")) {
                  Settings.chestStealerDelay = json.get("chestStealerDelay").getAsInt();
               }
            } catch (Throwable var18) {
               var1 = var18;
               throw var18;
            } finally {
               if (reader != null) {
                  if (var1 != null) {
                     try {
                        reader.close();
                     } catch (Throwable var17) {
                        var1.addSuppressed(var17);
                     }
                  } else {
                     reader.close();
                  }
               }

            }
         } catch (Exception e) {
            e.printStackTrace();
         }

      }
   }
}
