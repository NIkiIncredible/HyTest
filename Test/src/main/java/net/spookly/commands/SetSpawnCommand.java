package net.spookly.commands;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.math.vector.Location;
import com.hypixel.hytale.math.vector.Vector3d;
import com.hypixel.hytale.math.vector.Vector3f;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractPlayerCommand;
import com.hypixel.hytale.server.core.permissions.PermissionsModule;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import java.awt.*;
import net.spookly.Main;
import net.spookly.config.LobbySystemConfig;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

public class SetSpawnCommand extends AbstractPlayerCommand {

  private final Main main;

  public SetSpawnCommand(Main main) {
    super("setspawn", "Sets the spawn location at which the player spawns in world.");
    this.main = main;
  }

  @Override
  protected void execute(
      @NonNullDecl CommandContext commandContext,
      @NonNullDecl Store<EntityStore> store,
      @NonNullDecl Ref<EntityStore> ref,
      @NonNullDecl PlayerRef playerRef,
      @NonNullDecl World world) {
    boolean canUse =
        PermissionsModule.get().hasPermission(playerRef.getUuid(), "lobby.command.setspawn.use");
    if (canUse) {
      LobbySystemConfig lobbySystemConfig = main.getConfig().get();
      Vector3d playerLocation = playerRef.getTransform().getPosition();
      Vector3f playerRotation = playerRef.getTransform().getRotation();

      lobbySystemConfig.setLobbySpawn(playerLocation);
      lobbySystemConfig.setLobbySpawnLocation(
          new Location(world.getName(), playerLocation, playerRotation));

      main.getConfig().save();

      playerRef.sendMessage(Message.raw("Spawn saved in config!").color(Color.GREEN));
    } else {
      playerRef.sendMessage(
          Message.raw("You do not have permission to use this command.").color(Color.RED));
    }
  }
}
