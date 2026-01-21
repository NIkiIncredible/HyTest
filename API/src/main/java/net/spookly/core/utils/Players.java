package net.spookly.core.utils;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.math.vector.Transform;
import com.hypixel.hytale.math.vector.Vector3d;
import com.hypixel.hytale.protocol.SoundCategory;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.asset.type.soundevent.config.SoundEvent;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.CommandSender;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.universe.world.SoundUtil;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import javax.annotation.Nullable;

public final class Players {
   private Players() {
   }

   public static void sound(Sound sound, PlayerRef player) {
      sound(sound, player, 1.0F, 1.0F);
   }

   public static void sound(Sound sound, PlayerRef player, float volume, float pitch) {
      if (player != null && sound != null) {
         int idx = SoundEvent.getAssetMap().getIndex(sound.getId());
         if (idx != 0) {
            SoundUtil.playSoundEvent2dToPlayer(player, idx, SoundCategory.SFX, volume, pitch);
         }
      }
   }

   public static void msg(PlayerRef player, String message) {
      if (player != null && message != null) {
         Message prefix = Format.toMessage(Format.colorize(SchematicImporter.prefix));
         Message content = Format.toMessage(Format.colorize(message));
         player.sendMessage(Message.join(new Message[]{prefix, content}));
      }
   }

   public static void msg(PlayerRef player, List<String> messages) {
      if (messages != null) {
         messages.forEach(m -> msg(player, m));
      }
   }

   public static void msg(CommandSender sender, String message) {
      if (sender instanceof PlayerRef p) {
         msg(p, message);
      } else if (sender != null) {
         Util.log(Format.strip(message));
      }
   }

   public static void msg(CommandContext ctx, String message) {
      if (ctx != null && message != null) {
         ctx.sendMessage(Format.toMessage(Format.colorize(SchematicImporter.prefix + message)));
      }
   }

   public static void msg(CommandContext ctx, List<String> messages) {
      if (ctx != null && messages != null) {
         for (String m : messages) {
            msg(ctx, m);
         }
      }
   }

   public static void warn(PlayerRef player, String message) {
      if (player != null && message != null) {
         sound(Sound.ERROR, player);
         boolean hasColor = message.startsWith("§") || message.startsWith("&");
         msg(player, hasColor ? message : "&c" + message);
      }
   }

   public static void warn(CommandSender sender, String message) {
      if (sender instanceof PlayerRef p) {
         warn(p, message);
      } else if (sender != null) {
         Util.log("[WARN] " + Format.strip(message), true);
      }
   }

   @Nullable
   public static PlayerRef ref(Player player) {
      if (player == null) {
         return null;
      } else {
         Ref<EntityStore> ref = player.getReference();
         if (ref != null && ref.isValid()) {
            Store<EntityStore> store = ref.getStore();
            if (store.isInThread()) {
               return (PlayerRef)store.getComponent(ref, PlayerRef.getComponentType());
            } else {
               World world = ((EntityStore)store.getExternalData()).getWorld();
               return CompletableFuture.<PlayerRef>supplyAsync(() -> (PlayerRef)store.getComponent(ref, PlayerRef.getComponentType()), world).join();
            }
         } else {
            return null;
         }
      }
   }

   @Nullable
   public static Vector3d pos(PlayerRef player) {
      if (player == null) {
         return null;
      } else {
         Transform transform = player.getTransform();
         return transform != null ? transform.getPosition() : null;
      }
   }

   @Nullable
   public static World world(PlayerRef player) {
      if (player == null) {
         return null;
      } else {
         UUID worldUuid = player.getWorldUuid();
         return worldUuid != null ? Universe.get().getWorld(worldUuid) : null;
      }
   }

   public static enum Sound {
      ERROR("SFX_Creative_Play_Error"),
      CLICK("SFX_Stone_Build");

      private final String id;

      private Sound(String id) {
         this.id = id;
      }

      public String getId() {
         return this.id;
      }
   }
}
