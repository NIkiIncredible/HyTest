package net.spookly.LobbySystem;

import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.server.core.event.events.player.AddPlayerToWorldEvent;
import com.hypixel.hytale.server.core.event.events.player.PlayerReadyEvent;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.hypixel.hytale.server.core.util.Config;
import java.util.logging.Level;
import lombok.Getter;
import net.spookly.LobbySystem.command.BuildCommand;
import net.spookly.LobbySystem.command.SetSpawnCommand;
import net.spookly.LobbySystem.component.system.LobbyProtectionSystems;
import net.spookly.LobbySystem.config.LobbySystemConfig;
import net.spookly.LobbySystem.listener.AddPlayerToWorldListener;
import net.spookly.LobbySystem.listener.PlayerReadyListener;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

public class LobbySystem extends JavaPlugin {

  @Getter private static final HytaleLogger LOGGER = HytaleLogger.get("SpooklyLobby");

  @Getter
  private final Config<LobbySystemConfig> config =
      this.withConfig("LobbySystem", LobbySystemConfig.CODEC);

  // #region Commands
  @Getter SetSpawnCommand setSpawnCommand;
  @Getter BuildCommand buildCommand;
  // #endregion Commands

  // #region Event Listeners
  @Getter PlayerReadyListener playerReadyEvent;
  @Getter AddPlayerToWorldListener addPlayerToWorldListener;
  @Getter LobbyProtectionSystems lobbyProtectionSystems;

  // #endregion Event Listeners

  public LobbySystem(@NonNullDecl JavaPluginInit init) {
    super(init);
    this.config.load();

    this.setSpawnCommand = new SetSpawnCommand(this);
    this.buildCommand = new BuildCommand();

    this.playerReadyEvent = new PlayerReadyListener(this);
    this.addPlayerToWorldListener = new AddPlayerToWorldListener(this);

    LOGGER.at(Level.INFO).log("Spookly plugin loaded");
  }

  @Override
  protected void setup() {
    config.save();

    registerCommandHandlers();
    registerEventListener();
  }

  private void registerCommandHandlers() {
    LOGGER.at(Level.INFO).log("Begin registering commands...");

    this.getCommandRegistry().registerCommand(this.setSpawnCommand);
    this.getCommandRegistry().registerCommand(this.buildCommand);

    LOGGER.at(Level.INFO).log("Commands registered");
  }

  private void registerEventListener() {
    LOGGER.at(Level.INFO).log("Begin registering event listeners...");

    this.getEventRegistry().registerGlobal(PlayerReadyEvent.class, this.playerReadyEvent::execute);
    this.getEventRegistry()
        .registerGlobal(AddPlayerToWorldEvent.class, this.addPlayerToWorldListener::execute);

    this.getEntityStoreRegistry().registerSystem(new LobbyProtectionSystems.BreakBlockSystem());
    this.getEntityStoreRegistry().registerSystem(new LobbyProtectionSystems.PlaceBlockSystem());

    LOGGER.at(Level.INFO).log("Event listeners registered");
  }
}
