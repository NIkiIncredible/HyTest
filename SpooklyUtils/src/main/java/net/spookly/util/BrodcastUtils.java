package net.spookly.util;

import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.protocol.ItemWithAllMetadata;
import com.hypixel.hytale.protocol.packets.interface_.Notification;
import com.hypixel.hytale.protocol.packets.interface_.NotificationStyle;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.io.PacketHandler;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.Objects;

public class BrodcastUtils {
    public static void sendMessageToUniverse(@Nonnull Message message) {
        for(World world : Universe.get().getWorlds().values()) {
            world.execute(() -> {
                Store<EntityStore> store = world.getEntityStore().getStore();
                sendMessageToWorld(message, store);
            });
        }
    }

    public static void sendMessageToWorld(@Nonnull Message message, @Nonnull Store<EntityStore> store) {
        World world = ((EntityStore)store.getExternalData()).getWorld();
        for(PlayerRef playerRefComponent : world.getPlayerRefs()) {
            playerRefComponent.sendMessage(message);
        }
    }
}
