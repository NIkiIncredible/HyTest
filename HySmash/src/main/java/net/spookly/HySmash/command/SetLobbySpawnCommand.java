package net.spookly.HySmash.command;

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
import net.spookly.HySmash.HySmash;
import net.spookly.HySmash.config.HySmashConfig;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

public class SetLobbySpawnCommand extends AbstractPlayerCommand {

  private final HySmash plugin;
  private static final String COMMAND_NAME = "setlspawn";
  private static final String COMMAND_DESCRIPTION =
      "Sets the spawn location at which the player spawns in lobby.";

  public SetLobbySpawnCommand(HySmash plugin) {
    super(COMMAND_NAME, COMMAND_DESCRIPTION);
    this.plugin = plugin;
  }

  @Override
  protected void execute(
      @NonNullDecl CommandContext commandContext,
      @NonNullDecl Store<EntityStore> store,
      @NonNullDecl Ref<EntityStore> ref,
      @NonNullDecl PlayerRef playerRef,
      @NonNullDecl World world) {
    boolean canUse =
        PermissionsModule.get().hasPermission(playerRef.getUuid(), "smash.command.setlspawn.use");
    if (canUse) {
      HySmashConfig config = plugin.getConfig().get();
      Vector3d playerLocation = playerRef.getTransform().getPosition();
      Vector3f playerRotation = playerRef.getTransform().getRotation();

      config.setLobbySpawnLocation(new Location(world.getName(), playerLocation, playerRotation));

      plugin.getConfig().save();

      playerRef.sendMessage(Message.raw("Lobby spawn saved in config!").color(Color.GREEN));
    } else {
      playerRef.sendMessage(
          Message.raw("You do not have permission to use this command.").color(Color.RED));
    }
  }
}
