package net.spookly.HySmash;

import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.hypixel.hytale.server.core.util.Config;
import java.util.logging.Level;

import eu.mikart.adventure.platform.hytale.HytaleAudiences;
import lombok.Getter;
import net.spookly.HySmash.command.SetLobbySpawnCommand;
import net.spookly.HySmash.config.HySmashConfig;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

public class HySmash extends JavaPlugin {

  @Getter private static HySmash plugin;
  @Getter private static final HytaleLogger LOGGER = HytaleLogger.get("HySmash");
  private HytaleAudiences adventure;

  @Getter
  private final Config<HySmashConfig> config = this.withConfig("LobbySystem", HySmashConfig.CODEC);

  @Getter private final SetLobbySpawnCommand setLobbySpawnCommand;

  public HySmash(@NonNullDecl JavaPluginInit init) {
    super(init);
    plugin = this;
    this.adventure = HytaleAudiences.create(this);
    this.config.load();

    this.setLobbySpawnCommand = new SetLobbySpawnCommand(this);

    LOGGER.at(Level.INFO).log("Spookly HySmash plugin loaded");
  }

  @Override
  protected void setup() {
    config.save();
    registerCommandHandlers();
    registerEventListener();
  }

  @Override
  public void shutdown() {
    if (this.adventure != null) {
      this.adventure.close();
      this.adventure = null;
    }
  }

  private void registerCommandHandlers() {
    LOGGER.at(Level.INFO).log("Begin registering commands...");
    this.getCommandRegistry().registerCommand(this.setLobbySpawnCommand);

    LOGGER.at(Level.INFO).log("Commands registered");
  }

  private void registerEventListener() {
    LOGGER.at(Level.INFO).log("Begin registering event listeners...");

    LOGGER.at(Level.INFO).log("Event listeners registered");
  }

  @NonNull
  public HytaleAudiences adventure() {
    if (this.adventure == null) {
      throw new IllegalStateException("Tried to access Adventure when the plugin was disabled!");
    }
    return this.adventure;
  }
}
