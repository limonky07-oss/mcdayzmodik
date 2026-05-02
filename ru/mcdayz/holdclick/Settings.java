package ru.mcdayz.holdclick;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Settings {
   public static int guiKey = 54;
   public static int ctrlAttackKey = 29;
   public static int quickStairsKey = 47;
   public static boolean healingOverlayEnabled = true;
   public static boolean holdclickEnabled = true;
   public static float currentCPS = 20.0F;
   public static float digSpamCount = 3.0F;
   public static final long AWP_COOLDOWN = 1550L;
   public static boolean predictEnabled = true;
   public static boolean showOwnCD = true;
   public static float bulletSpeed = 78.41F;
   public static float predictRadius = 0.1F;
   public static float healingScale = 0.4F;
   public static float healingHeight = 0.8F;
   public static float healingSide = 0.0F;
   public static float healingSpacing = 1.2F;
   public static int healingKey = 45;
   public static boolean playerAlertEnabled = false;
   public static float alertDistance = 100.0F;
   public static boolean espBoxEnabled = true;
   public static float espHue = 0.0F;
   public static float espSaturation = 1.0F;
   public static float espBrightness = 1.0F;
   public static float espAlpha = 0.5F;
   public static float scannerScale = 0.05F;
   public static float scannerHeight = 2.5F;
   public static float scannerSide = 1.4F;
   public static int scannerKey = 34;
   public static boolean nametagsEnabled = true;
   public static boolean healthDisplayEnabled = true;
   public static boolean rainbowHitboxEnabled = true;
   public static boolean hitboxEggsEnabled = false;
   public static boolean hitMarkerEnabled = false;
   public static int hitMarkerStyle = 0;
   public static float hitMarkerR = 1.0F;
   public static float hitMarkerG = 0.3F;
   public static float hitMarkerB = 0.0F;
   public static boolean showKillstreak = true;
   public static boolean hideTabEnabled = false;
   public static boolean hideScoreboardEnabled = false;
   public static boolean fakeNameEnabled = false;
   public static String fakeName = "Player";
   public static Map<String, String> customPlayerNames = new HashMap();
   public static boolean chatBackgroundEnabled = true;
   public static boolean damageIndicatorsEnabled = true;
   public static int damageIndLifeTime = 1200;
   public static float damageIndR = 1.0F;
   public static boolean autoSprintEnabled = false;
   public static boolean inventoryWalkEnabled = false;
   public static boolean inventoryWalkStrict = false;
   public static boolean freecamEnabled = false;
   public static int freecamSpeed = 5;
   public static boolean freecamCancelPackets = true;
   public static boolean chestStealerEnabled = false;
   public static int chestStealerDelay = 4;
   public static boolean fullbrightEnabled = false;
   public static boolean noFallEnabled = false;
   public static boolean velocityEnabled = false;
   public static float velocityPercent = 0.0F;
   public static boolean stepEnabled = false;
   public static float stepHeight = 1.0F;
   public static boolean inventoryMoveEnabled = true;
   public static boolean fastPlaceEnabled = false;
   public static boolean antiAFKEnabled = false;
   public static int zoomKey = 44;
   public static float zoomLevel = 4.0F;
   public static boolean flySpeedEnabled = false;
   public static float flySpeedMultiplier = 2.0F;
   public static int flyBypassMode = 0;
   public static boolean showFPS = true;
   public static boolean showCoords = true;
   public static boolean showSpeed = false;
   public static boolean showPing = true;
   public static boolean autoRespawnEnabled = false;
   public static int autoRespawnDelay = 2000;
   public static boolean chestESPEnabled = false;
   public static boolean tracersEnabled = false;
   public static float tracerWidth = 2.0F;
   public static float tracerAlpha = 0.8F;
   public static boolean xrayEnabled = false;
   public static boolean killauraEnabled = false;
   public static float killauraRange = 4.0F;
   public static float killauraCPS = 10.0F;
   public static boolean killauraPlayers = true;
   public static boolean killauraRotate = true;
   public static boolean macroDebugEnabled = false;
   public static boolean macroDebugConsole = false;
   public static int awpMacroSlotFrom = 0;
   public static int awpMacroSlotTo = 2;
   public static int awpForceSlot0Ticks = 1;
   public static int awpScopeTicks = 3;
   public static int awpShootTicks = 2;
   public static int awpForceSlot2Ticks = 1;
   public static int awpMaxForceAttempts = 25;
   public static long awpMinActivationDelayMs = 500L;
   public static boolean awpSafeMode = true;
   public static int awpScopePackets = 5;
   public static int awpShootPackets = 5;
   public static int awpSlotChangePackets = 2;
   public static boolean awpRandomizeTimings = true;
   public static int quickStairsSlot1 = 1;
   public static int quickStairsSlot2 = 3;
   public static int quickStairsSlot3 = 4;
   public static int quickStairsReturnSlot = 2;
   public static int quickStairsSwapWaitTicks = 2;
   public static int quickStairsPreUseTicks = 1;
   public static int quickStairsUseTicks = 2;
   public static int quickStairsPostUseTicks = 1;
   public static int quickStairsSwapBackTicks = 2;
   public static int quickStairsSwapBackMaxAttempts = 10;
   public static boolean quickStairsSafeMode = true;
   public static int quickStairsUsePackets = 2;
   public static boolean quickStairsRandomizeTimings = true;
   public static boolean hitSoundEnabled = true;
   public static String hitSoundType = "PLING";
   public static float hitSoundVolume = 1.0F;
   public static boolean killSoundEnabled = true;
   public static String killSoundType = "EXPLODE";
   public static float killSoundVolume = 1.0F;
   public static boolean headshotSoundEnabled = true;
   public static String headshotSoundType = "BELL";
   public static float headshotSoundVolume = 1.0F;
   public static boolean autoSortEnabled = false;
   public static Map<String, Integer> sortRules = new LinkedHashMap<String, Integer>() {
      {
         this.put("awp", 0);
         this.put("ak", 1);
         this.put("патрон", 2);
         this.put("аптечка", 3);
         this.put("бинт", 4);
         this.put("гранат", 5);
         this.put("еда", 6);
         this.put("факел", 7);
      }
   };
   public static boolean chestSortEnabled = true;
   public static int chestSortStartRow = 1;
   public static boolean chestSortSpacing = true;
   public static int chestSortDelay = 2;
   public static Map<String, List<String>> chestSortGroups = new LinkedHashMap<String, List<String>>() {
      {
         this.put("Оружие", new ArrayList<String>() {
            {
               this.add("diamond_sword");
               this.add("iron_sword");
            }
         });
         this.put("Инструменты", new ArrayList<String>() {
            {
               this.add("diamond_pickaxe");
               this.add("diamond_shovel");
               this.add("diamond_axe");
            }
         });
         this.put("Еда", new ArrayList<String>() {
            {
               this.add("cooked_beef");
               this.add("bread");
            }
         });
      }
   };
   public static Map<String, Integer> chestGroupOrder = new LinkedHashMap<String, Integer>() {
      {
         this.put("Оружие", 1);
         this.put("Инструменты", 2);
         this.put("Еда", 3);
      }
   };
}
