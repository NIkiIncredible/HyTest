package net.spookly.listener;

import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.event.events.player.PlayerConnectEvent;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.util.EventTitleUtil;
import java.awt.*;
import net.spookly.utils.CameraUtils;

public class PlayerConnectListener {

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

    CameraUtils.setCameraToSidescroll(playerRef);
    //    Teleport spawnTeleport = new Teleport(world, new Vector3d(0, 1, 0), new Vector3f(0, 0,
    // 0));
    //    world
    //        .getEntityStore()
    //        .getStore()
    //        .addComponent(playerRef.getReference(), Teleport.getComponentType(), spawnTeleport);
  }
}
