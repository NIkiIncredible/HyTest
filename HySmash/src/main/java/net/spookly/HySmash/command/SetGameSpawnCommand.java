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
import net.spookly.HySmash.HySmash;
import net.spookly.HySmash.config.HySmashConfig;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

import java.awt.*;

public class SetGameSpawnCommand extends AbstractPlayerCommand {

  private final HySmash plugin;
  private static final String COMMAND_NAME = "setgspawn";
  private static final String COMMAND_DESCRIPTION =
      "Sets the spawn location at which the player spawns in gane.";

  private int index = 0;

  public SetGameSpawnCommand(HySmash plugin) {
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
        PermissionsModule.get().hasPermission(playerRef.getUuid(), "smash.command.setgspawn.use");
    if (canUse) {
      HySmashConfig config = plugin.getConfig().get();
      Vector3d playerLocation = playerRef.getTransform().getPosition();
      Vector3f playerRotation = playerRef.getTransform().getRotation();
      Location[] locations = config.getGameSpawnLocations();

      locations[index] = new Location(world.getName(), playerLocation, playerRotation);
      config.setGameSpawnLocations(locations);
      index++;

      plugin.getConfig().save();

      playerRef.sendMessage(Message.raw("Lobby spawn saved in config!").color(Color.GREEN));
    } else {
      playerRef.sendMessage(
          Message.raw("You do not have permission to use this command.").color(Color.RED));
    }
  }
}
