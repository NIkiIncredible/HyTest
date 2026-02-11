package net.spookly.struc;

import javax.annotation.Nonnull;

import com.hypixel.hytale.event.IBaseEvent;

public interface Listener<EventType extends IBaseEvent<?>> {
    void execute(@Nonnull EventType event);
}
