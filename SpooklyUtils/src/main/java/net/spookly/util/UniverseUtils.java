package net.spookly.util;

import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;

import javax.annotation.Nonnull;

public class UniverseUtils {
    public static void runToUniverse(@Nonnull UniverseRunnable runnable) {
        for(World world : Universe.get().getWorlds().values()) {
            world.execute(() -> {
                Store<EntityStore> store = world.getEntityStore().getStore();
                runnable.run(world, store);
            });
        }
    }

    public static void runToWorld(@Nonnull World world, @Nonnull UniverseRunnable runnable) {
        world.execute(() -> {
            Store<EntityStore> store = world.getEntityStore().getStore();
            runnable.run(world, store);
        });
    }

    public static void runToPlayers(@Nonnull PlayerRunnable runnable) {
        for(PlayerRef playerRef : Universe.get().getPlayers()) {
            runnable.run(playerRef);
        }
    }



    @FunctionalInterface
    public interface UniverseRunnable {
        void run(@Nonnull World world, @Nonnull Store<EntityStore> store);
    }

    @FunctionalInterface
    public interface PlayerRunnable {
        void run(@Nonnull PlayerRef playerRef);
    }
}
