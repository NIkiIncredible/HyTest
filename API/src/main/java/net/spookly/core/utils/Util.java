package net.spookly.core.utils;

import com.hypixel.hytale.server.core.HytaleServer;
import com.hypixel.hytale.server.core.asset.type.blocktype.config.BlockType;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

public final class Util {
   private static final Map<String, Long> cooldowns = new ConcurrentHashMap<>();
   private static final Map<PlayerRef, Map<String, Object>> playerData = new ConcurrentHashMap<>();
   private static final Map<String, String> BLOCK_MAP = new ConcurrentHashMap<>();

   private Util() {
   }

   public static void log(String msg) {
      log(msg, false);
   }

   public static void log(String msg, boolean warn) {
      String prefix = "[HSI] " + (warn ? "[WARN] " : "");
      System.out.println(prefix + msg);
   }

   public static void schedule(Runnable task, int ticks) {
      HytaleServer.SCHEDULED_EXECUTOR.schedule(task, ticks * 50L, TimeUnit.MILLISECONDS);
   }

   public static ScheduledFuture<?> repeat(Runnable task, int delayTicks, int periodTicks) {
      return HytaleServer.SCHEDULED_EXECUTOR.scheduleAtFixedRate(task, delayTicks * 50L, periodTicks * 50L, TimeUnit.MILLISECONDS);
   }

   public static boolean cooldown(String id, int ticks) {
      long now = System.currentTimeMillis();
      long last = cooldowns.getOrDefault(id, 0L);
      long duration = ticks * 50L;
      if (now - last >= duration) {
         cooldowns.put(id, now);
         return true;
      } else {
         return false;
      }
   }

   public static int remaining(String id, int totalTicks) {
      long now = System.currentTimeMillis();
      long last = cooldowns.getOrDefault(id, now);
      long duration = totalTicks * 50L;
      long elapsed = now - last;
      return elapsed >= duration ? 0 : (int)((duration - elapsed) / 50L);
   }

   public static String formatCooldown(String id, int totalTicks) {
      int rem = remaining(id, totalTicks);
      if (rem <= 0) {
         return "Ready!";
      } else {
         int s = rem / 20;
         return s < 60 ? s + "s" : s / 60 + "m " + s % 60 + "s";
      }
   }

   public static void clearCooldown(String id) {
      cooldowns.remove(id);
   }

   public static void clearAllCooldowns() {
      cooldowns.clear();
   }

   public static void setData(PlayerRef player, String key, Object value) {
      playerData.computeIfAbsent(player, k -> new ConcurrentHashMap<>()).put(key, value);
   }

   @Nullable
   public static Object getData(PlayerRef player, String key) {
      Map<String, Object> data = playerData.get(player);
      return data != null ? data.get(key) : null;
   }

   public static int getDataInt(PlayerRef player, String key) {
      Object val = getData(player, key);
      return val instanceof Number ? ((Number)val).intValue() : 0;
   }

   public static String getDataString(PlayerRef player, String key) {
      Object val = getData(player, key);
      return val != null ? val.toString() : "";
   }

   public static boolean getDataBool(PlayerRef player, String key) {
      Object val = getData(player, key);
      return val instanceof Boolean && (Boolean)val;
   }

   public static void clearData(PlayerRef player) {
      playerData.remove(player);
   }

   public static void clearAllData() {
      playerData.clear();
   }

   public static String blockId(String requested) {
      if (requested == null) {
         return "Cloth_Block_Wool_White";
      } else if (BLOCK_MAP.containsKey(requested)) {
         return BLOCK_MAP.get(requested);
      } else {
         return requested.startsWith("hytale:") ? "Cloth_Block_Wool_White" : requested;
      }
   }

   @Nullable
   public static String getBlockAt(World world, int x, int y, int z) {
      if (world == null) {
         return null;
      } else {
         try {
            int blockIndex = world.getBlock(x, y, z);
            if (blockIndex <= 0) {
               return "air";
            } else {
               BlockType bt = (BlockType)BlockType.getAssetMap().getAsset(blockIndex);
               return bt != null ? bt.getId() : "air";
            }
         } catch (Exception var6) {
            return null;
         }
      }
   }

   public static boolean isEmpty(String s) {
      return s == null || s.isEmpty();
   }

   public static boolean isBlank(String s) {
      return s == null || s.trim().isEmpty();
   }

   public static boolean validatePlayer(PlayerRef player, String context) {
      if (player == null) {
         log("Null player in " + context, true);
         return false;
      } else {
         return true;
      }
   }

   public static boolean requireNotNull(Object obj, PlayerRef player, String fieldName) {
      if (obj == null) {
         if (player != null) {
            Players.warn(player, fieldName + " is required!");
         }

         return false;
      } else {
         return true;
      }
   }

   public static boolean inRange(int value, int min, int max) {
      return value >= min && value <= max;
   }

   public static int clamp(int value, int min, int max) {
      return Math.max(min, Math.min(max, value));
   }

   public static double clamp(double value, double min, double max) {
      return Math.max(min, Math.min(max, value));
   }

   public static int parseInt(String s, int defaultValue) {
      if (isEmpty(s)) {
         return defaultValue;
      } else {
         try {
            return Integer.parseInt(s.trim());
         } catch (NumberFormatException var3) {
            return defaultValue;
         }
      }
   }

   public static double parseDouble(String s, double defaultValue) {
      if (isEmpty(s)) {
         return defaultValue;
      } else {
         try {
            return Double.parseDouble(s.trim());
         } catch (NumberFormatException var4) {
            return defaultValue;
         }
      }
   }

   static {
      BLOCK_MAP.put("hytale:red_wool", "Cloth_Block_Wool_Red");
      BLOCK_MAP.put("hytale:white_wool", "Cloth_Block_Wool_White");
      BLOCK_MAP.put("hytale:stone", "Rock_Stone");
      BLOCK_MAP.put("hytale:dirt", "Dirt_Block");
      BLOCK_MAP.put("hytale:air", "Air");
   }

   public static enum CommonPluginSound {
      ERROR(GameSound.SFX_Creative_Play_Error),
      NOTIFICATION(GameSound.SFX_Attn_Moderate),
      CONFIRM(GameSound.SFX_Skeleton_Mage_Spellbook_Charge),
      NOTE(GameSound.SFX_Bat_Alerted),
      CLICK(GameSound.SFX_Stone_Build),
      LEVEL_UP(GameSound.SFX_Minigame_Fanfare),
      FAIL(GameSound.SFX_Creative_Play_Error);

      private final GameSound sound;

      private CommonPluginSound(GameSound s) {
         this.sound = s;
      }

      public GameSound getSound() {
         return this.sound;
      }
   }

   public static enum GameSound {
      SFX_Creative_Play_Error,
      SFX_Attn_Moderate,
      SFX_Skeleton_Mage_Spellbook_Charge,
      SFX_Bat_Alerted,
      SFX_Stone_Build,
      SFX_Player_Hurt,
      SFX_Health_Gain,
      SFX_Minigame_Fanfare,
      SFX_Minigame_Victory,
      SFX_Minigame_Defeat,
      SFX_Minigame_Horn,
      SFX_Minigame_Completed,
      SFX_Monster_Alert,
      SFX_Player_Jump,
      SFX_Player_Fall,
      SFX_Player_Death,
      SFX_Player_Pickup_Item,
      SFX_Player_Drop_Item,
      SFX_Player_Craft_Item_Inventory,
      SFX_Item_Break,
      SFX_Item_Repair,
      SFX_Chest_Wooden_Open,
      SFX_Chest_Wooden_Close,
      SFX_Chest_Legendary_Open,
      SFX_Door_Wooden_Open,
      SFX_Door_Wooden_Close,
      SFX_Workbench_Open,
      SFX_Workbench_Close,
      SFX_Health_Potion_Drink,
      SFX_Potion_Drink_Success,
      SFX_Zombie_Death,
      SFX_Zombie_Hurt,
      SFX_Sword_T2_Impact,
      SFX_Bow_T2_Shoot,
      SFX_Arrow_FullCharge_Hit,
      SFX_Shield_T2_Impact,
      EMPTY;
   }
}
