package net.spookly.utils;

import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;

public class ECSUtils {

  public static Store<EntityStore> getStoreFromWorld(String world) {
    World worldInstance = WorldUtils.getWorldFromName(world);
    return getStoreFromWorld(worldInstance);
  }

  public static Store<EntityStore> getStoreFromWorld(World world) {
    Store<EntityStore> store = world.getEntityStore().getStore();
    return store;
  }
}
