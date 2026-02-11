package net.spookly.listener;

import com.hypixel.hytale.protocol.packets.interface_.NotificationStyle;
import com.hypixel.hytale.server.core.HytaleServer;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.event.events.player.PlayerConnectEvent;
import com.hypixel.hytale.server.core.event.events.player.PlayerReadyEvent;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import com.hypixel.hytale.server.core.util.EventTitleUtil;
import com.hypixel.hytale.server.core.util.NotificationUtil;
import java.awt.*;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import net.spookly.Main;
import net.spookly.config.LobbySystemConfig;
import net.spookly.utils.TeleportUtils;
import net.spookly.utils.WorldUtils;

public class PlayerConnectListener {

  private final Main main;
  private final LobbySystemConfig lobbySystemConfig;

  public PlayerConnectListener(Main main) {
    this.main = main;
    this.lobbySystemConfig = main.getConfig().get();
  }

  public void execute(PlayerConnectEvent event) {
    PlayerRef playerRef = event.getPlayerRef();
    World world = Universe.get().getWorld("bingo_lobby");
    //    if (world == null) return;

    Message message = Message.raw("Welcome to Spookly!");
    event.getPlayerRef().sendMessage(Message.join(message, message.color(Color.CYAN).bold(true)));

    EventTitleUtil.showEventTitleToPlayer(
        event.getPlayerRef(), Message.raw("3"), Message.raw("Game starts in"), true, null, 5, 1, 1);

    Universe.get()
        .sendMessage(
            Message.raw("Player %s has joined the server").param("s", playerRef.getUsername()));

    //    CameraUtils.setCameraToSidescroll(playerRef);
    //    Teleport spawnTeleport = new Teleport(world, new Vector3d(0, 1, 0), new Vector3f(0, 0,
    // 0));
    //    world
    //        .getEntityStore()
    //        .getStore()
    //        .addComponent(playerRef.getReference(), Teleport.getComponentType(), spawnTeleport);
  }

  public void execute(PlayerReadyEvent event) {
    var ref = event.getPlayerRef();
    if (ref.isValid()) {
      return;
    }

    var store = ref.getStore();

    EntityStore entityStore = store.getExternalData();
    World world = entityStore.getWorld();
    //        Universe.get().getWorld("instance-Default_Void-333d7ec0-d279-4aa1-8b60-a11d0b9c1272");
    world.execute(
        () -> {
          PlayerRef playerRef = store.getComponent(ref, PlayerRef.getComponentType());
          if (playerRef == null) {
            return;
          }
          NotificationUtil.sendNotificationToUniverse(
              Message.raw(playerRef.getUsername()), "Plus", NotificationStyle.Success);
          teleportPlayerToSpawn(playerRef, world);
        });
  }

  private void teleportPlayerToSpawn(PlayerRef playerRef, World world) {
    HytaleServer.SCHEDULED_EXECUTOR.schedule(
        () -> {
          if (!playerRef.isValid()) {
            main.getLogger()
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
            main.getLogger().at(Level.WARNING).log("World could not be found");
          }
        },
        2,
        TimeUnit.SECONDS);
  }
}
