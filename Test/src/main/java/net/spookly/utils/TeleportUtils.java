package net.spookly.utils;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.math.vector.Vector3d;
import com.hypixel.hytale.math.vector.Vector3f;
import com.hypixel.hytale.server.core.modules.entity.teleport.Teleport;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;

public class TeleportUtils {
  public static void teleport(PlayerRef player, Vector3d location) {
    teleport(player, location, new Vector3f(0, 0, 0));
  }

  public static void teleport(PlayerRef player, Vector3d location, Vector3f rotation) {
    var playerWorldUUID = player.getWorldUuid();
    if (playerWorldUUID == null) return;
    World world = Universe.get().getWorld(playerWorldUUID);
    teleport(player, world, location, rotation);
  }

  public static void teleport(PlayerRef player, World world, Vector3d location, Vector3f rotation) {
    Ref<EntityStore> playerRef = player.getReference();
    if (playerRef == null) return;

    Teleport spawnTeleport = Teleport.createForPlayer(world, location, rotation);
    world
        .getEntityStore()
        .getStore()
        .addComponent(playerRef, Teleport.getComponentType(), spawnTeleport);
  }
}
