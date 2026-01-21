package net.spookly;

import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.server.core.HytaleServer;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.event.events.player.AddPlayerToWorldEvent;
import com.hypixel.hytale.server.core.event.events.player.PlayerConnectEvent;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.util.EventTitleUtil;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Level;
import net.spookly.listener.AddPlayerToWorldListener;
import net.spookly.listener.PlayerConnectListener;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

public class Main extends JavaPlugin {

  private static final HytaleLogger LOGGER = HytaleLogger.get("Spookly");

  PlayerConnectListener playerConnectListener;
  AddPlayerToWorldListener addPlayerToWorldListener;

  //  LoopSystem loopSystem;

  public Main(@NonNullDecl JavaPluginInit init) {
    super(init);

    playerConnectListener = new PlayerConnectListener();
    addPlayerToWorldListener = new AddPlayerToWorldListener();
    //    loopSystem = new LoopSystem();

    LOGGER.at(Level.INFO).log("Spookly plugin initialized");
  }

  @Override
  protected void setup() {
    this.getEventRegistry()
        .registerGlobal(PlayerConnectEvent.class, playerConnectListener::execute);
    this.getEventRegistry()
        .registerGlobal(AddPlayerToWorldEvent.class, addPlayerToWorldListener::execute);
    LOGGER.at(Level.INFO).log("Spookly listner registerd");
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
