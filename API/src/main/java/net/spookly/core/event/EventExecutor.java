package net.spookly.core.event;


import lombok.NonNull;

/**
 * Interface representing an event executor in the Spookly system.
 */
public interface EventExecutor {

    /**
     * Registers an event subscriber for a specified event class.
     *
     * @param <T>      the type of event.
     * @param aClass   the event class to register.
     * @param listener the event subscriber to register.
     */
    public <T extends Event> void register(Class<T> aClass, @NonNull EventSubscriber<T> listener);

    /**
     * Unregisters an event subscriber.
     *
     * @param <T>      the type of event.
     * @param listener the event subscriber to unregister.
     */
    public <T extends Event> void unregister(@NonNull EventSubscriber<T> listener);
}
