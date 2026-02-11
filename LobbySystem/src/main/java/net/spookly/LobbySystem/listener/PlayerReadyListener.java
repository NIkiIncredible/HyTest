package net.spookly.LobbySystem.listener;

import com.hypixel.hytale.protocol.packets.interface_.NotificationStyle;
import com.hypixel.hytale.server.core.HytaleServer;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.event.events.player.PlayerReadyEvent;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import com.hypixel.hytale.server.core.util.NotificationUtil;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import net.spookly.LobbySystem.LobbySystem;
import net.spookly.LobbySystem.config.LobbySystemConfig;
import net.spookly.struc.Listener;
import net.spookly.util.TeleportUtils;
import net.spookly.util.WorldUtils;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

public class PlayerReadyListener implements Listener<PlayerReadyEvent> {

  private final LobbySystem lobbySystem;
  private final LobbySystemConfig lobbySystemConfig;

  public PlayerReadyListener(LobbySystem lobbySystem) {
    this.lobbySystem = lobbySystem;
    this.lobbySystemConfig = lobbySystem.getConfig().get();
  }

  @Override
  public void execute(@NonNullDecl PlayerReadyEvent event) {
    var ref = event.getPlayerRef();
    if (ref.isValid()) {
      return;
    }

    var store = ref.getStore();

    EntityStore entityStore = store.getExternalData();
    World world = entityStore.getWorld();
    world.execute(
        () -> {
          PlayerRef playerRef = store.getComponent(ref, PlayerRef.getComponentType());
          if (playerRef == null) {
            return;
          }
          NotificationUtil.sendNotificationToUniverse(
              Message.raw(playerRef.getUsername()), "Plus", NotificationStyle.Success);
          //          teleportPlayerToSpawn(playerRef, world);
        });
  }

  private void teleportPlayerToSpawn(PlayerRef playerRef, World world) {
    HytaleServer.SCHEDULED_EXECUTOR.schedule(
        () -> {
          if (!playerRef.isValid()) {
            lobbySystem
                .getLogger()
                .at(Level.WARNING)
                .log("Player ref no longer valid for cross-world teleport");
            return;
          }

          World targetWorld =
              WorldUtils.getWorldFromName(lobbySystemConfig.getLobbySpawnLocation().getWorld());
          if (targetWorld != null) {
            world.execute(
                () -> {
                  var position = lobbySystemConfig.getLobbySpawnLocation().getPosition();
                  var rotation = lobbySystemConfig.getLobbySpawnLocation().getRotation();
                  TeleportUtils.teleport(playerRef, targetWorld, position, rotation);
                });
          } else {
            lobbySystem.getLogger().at(Level.WARNING).log("World could not be found");
          }
        },
        5,
        TimeUnit.SECONDS);
  }
}
