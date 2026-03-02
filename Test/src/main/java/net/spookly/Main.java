package net.spookly;

import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.server.core.HytaleServer;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.event.events.player.AddPlayerToWorldEvent;
import com.hypixel.hytale.server.core.event.events.player.PlayerConnectEvent;
import com.hypixel.hytale.server.core.event.events.player.PlayerDisconnectEvent;
import com.hypixel.hytale.server.core.event.events.player.PlayerReadyEvent;
import com.hypixel.hytale.server.core.io.adapter.PacketAdapters;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.util.Config;
import com.hypixel.hytale.server.core.util.EventTitleUtil;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Level;
import lombok.Getter;
import net.spookly.commands.RouteCommand;
import net.spookly.commands.SetSpawnCommand;
import net.spookly.commands.UiCmd;
import net.spookly.config.LobbySystemConfig;
import net.spookly.listener.AddPlayerToWorldListener;
import net.spookly.listener.PlayerConnectListener;
import net.spookly.listener.doublejump.DoubleJumpFilter;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

public class Main extends JavaPlugin {

  @Getter private static final HytaleLogger LOGGER = HytaleLogger.get("SpooklyLobby");

  @Getter
  private final Config<LobbySystemConfig> config =
      this.withConfig("LobbySystem", LobbySystemConfig.CODEC);

  PlayerConnectListener playerConnectListener;
  AddPlayerToWorldListener addPlayerToWorldListener;
  DoubleJumpFilter doubleJumpFilter;

  SetSpawnCommand setSpawnCommand;

  //  LoopSystem loopSystem;

  public Main(@NonNullDecl JavaPluginInit init) {
    super(init);

    this.config.load();
    LOGGER.at(Level.INFO).log("Config loaded");

    this.playerConnectListener = new PlayerConnectListener(this);
    this.addPlayerToWorldListener = new AddPlayerToWorldListener();
    this.doubleJumpFilter = new DoubleJumpFilter();

    this.setSpawnCommand = new SetSpawnCommand(this);
    //    loopSystem = new LoopSystem();

    LOGGER.at(Level.INFO).log("Spookly plugin initialized");
  }

  @Override
  protected void setup() {
    this.getEventRegistry()
        .registerGlobal(PlayerConnectEvent.class, playerConnectListener::execute);
    this.getEventRegistry()
        .registerGlobal(AddPlayerToWorldEvent.class, addPlayerToWorldListener::execute);
    this.getEventRegistry().registerGlobal(PlayerReadyEvent.class, playerConnectListener::execute);
    this.getEventRegistry()
        .registerGlobal(PlayerDisconnectEvent.class, e -> doubleJumpFilter.clear(e.getPlayerRef()));
    LOGGER.at(Level.INFO).log("Spookly listener registered");

    PacketAdapters.registerInbound(doubleJumpFilter);
    LOGGER.at(Level.INFO).log("Spookly packet registered");

    this.getCommandRegistry().registerCommand(new RouteCommand());
    this.getCommandRegistry().registerCommand(this.setSpawnCommand);
    this.getCommandRegistry().registerCommand(new UiCmd("ui", "lul"));
    LOGGER.at(Level.INFO).log("Commands registered");

    testScheduler();
  }

  private void testScheduler() {
    AtomicInteger i = new AtomicInteger(200);

    var scheduler =
        HytaleServer.SCHEDULED_EXECUTOR.scheduleAtFixedRate(
            () -> {
              EventTitleUtil.showEventTitleToUniverse(
                  Message.raw(String.valueOf(i.get())),
                  Message.raw("Game starts in"),
                  false,
                  "Clock",
                  1,
                  0,
                  0);
              Universe.get().sendMessage(Message.raw("Test message sec:" + i.get()));
              i.getAndDecrement();
            },
            0,
            1,
            java.util.concurrent.TimeUnit.SECONDS);

    scheduler.cancel(false);
  }
}
