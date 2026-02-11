package net.spookly.LobbySystem.command;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractPlayerCommand;
import com.hypixel.hytale.server.core.permissions.PermissionsModule;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

public class BuildCommand extends AbstractPlayerCommand {

  @Getter public static final List<PlayerRef> playersInBuildMode = new ArrayList<>();

  public BuildCommand() {
    super("build", "Add yourself or other players into build mode");
  }

  @Override
  protected void execute(
      @NonNullDecl CommandContext commandContext,
      @NonNullDecl Store<EntityStore> store,
      @NonNullDecl Ref<EntityStore> ref,
      @NonNullDecl PlayerRef playerRef,
      @NonNullDecl World world) {
    boolean canUse =
        PermissionsModule.get().hasPermission(playerRef.getUuid(), "lobby.command.build.use");

    if (canUse) {
      playersInBuildMode.add(playerRef);
      playerRef.sendMessage(Message.raw("Spawn saved in config!").color(Color.GREEN));
    } else {
      playerRef.sendMessage(
          Message.raw("You do not have permission to use this command.").color(Color.RED));
    }
  }
}
