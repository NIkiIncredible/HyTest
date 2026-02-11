package net.spookly.commands;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.arguments.system.DefaultArg;
import com.hypixel.hytale.server.core.command.system.arguments.system.RequiredArg;
import com.hypixel.hytale.server.core.command.system.arguments.types.ArgTypes;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractPlayerCommand;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

public class RouteCommand extends AbstractPlayerCommand {

  private final DefaultArg<Integer> portArg;
  private final RequiredArg<String> ipArg;

  public RouteCommand() {
    super("route", "Connects you to a server");

    this.ipArg = withRequiredArg("ip", "IP address to connect to", ArgTypes.STRING);

    this.portArg =
        withDefaultArg("port", "Port to connect to", ArgTypes.INTEGER, 5022, "5022 (default)");
  }

  @Override
  protected void execute(
      @NonNullDecl CommandContext commandContext,
      @NonNullDecl Store<EntityStore> store,
      @NonNullDecl Ref<EntityStore> ref,
      @NonNullDecl PlayerRef playerRef,
      @NonNullDecl World world) {
    playerRef.referToServer(ipArg.get(commandContext), portArg.get(commandContext));
  }
}
