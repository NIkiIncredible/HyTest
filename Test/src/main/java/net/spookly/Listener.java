package net.spookly;

import com.hypixel.hytale.event.IBaseEvent;
import javax.annotation.Nonnull;

public interface Listener<EventType extends IBaseEvent<?>> {
  void execute(@Nonnull EventType event);
}
