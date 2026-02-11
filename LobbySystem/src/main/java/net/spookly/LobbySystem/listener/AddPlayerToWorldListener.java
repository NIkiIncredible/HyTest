package net.spookly.LobbySystem.listener;

import com.hypixel.hytale.math.vector.Transform;
import com.hypixel.hytale.server.core.event.events.player.AddPlayerToWorldEvent;
import com.hypixel.hytale.server.core.universe.world.SpawnUtil;
import net.spookly.LobbySystem.LobbySystem;
import net.spookly.LobbySystem.config.LobbySystemConfig;
import net.spookly.struc.Listener;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

public class AddPlayerToWorldListener implements Listener<AddPlayerToWorldEvent> {

  private final LobbySystemConfig lobbySystemConfig;

  public AddPlayerToWorldListener(LobbySystem lobbySystem) {
    this.lobbySystemConfig = lobbySystem.getConfig().get();
  }

  @Override
  public void execute(@NonNullDecl AddPlayerToWorldEvent event) {
    var position = lobbySystemConfig.getLobbySpawnLocation().getPosition();
    var rotation = lobbySystemConfig.getLobbySpawnLocation().getRotation();

    SpawnUtil.applyTransform(event.getHolder(), new Transform(position, rotation));
  }
}
