package net.spookly.utils;

import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.universe.world.World;

public class WorldUtils {
  public static World getWorldFromName(String name) {
    World world = Universe.get().getWorld(name);
    if (world == null) Universe.get().getDefaultWorld();
    return world;
  }
}
