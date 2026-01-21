package net.spookly.listener;

import com.hypixel.hytale.server.core.event.events.player.AddPlayerToWorldEvent;
import net.spookly.Listener;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

public class AddPlayerToWorldListener implements Listener<AddPlayerToWorldEvent> {
  @Override
  public void execute(@NonNullDecl AddPlayerToWorldEvent event) {
    event.setBroadcastJoinMessage(false);
  }
}
