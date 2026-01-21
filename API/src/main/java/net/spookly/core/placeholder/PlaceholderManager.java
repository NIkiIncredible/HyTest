package net.spookly.core.placeholder;


import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.universe.PlayerRef;

/**
 * Interface representing the manager for placeholders in the Spookly system.
 */
public interface PlaceholderManager {

    /**
     * Registers a placeholder with a handler.
     *
     * @param placeholder the placeholder string.
     * @param handler     the handler for replacing the placeholder.
     * @deprecated Use {@link #registerPlaceholder(Placeholder)} instead.
     */
    @Deprecated
    void registerPlaceholder(String placeholder, replaceHandler handler);

    /**
     * Registers a placeholder.
     *
     * @param placeholder the placeholder to register.
     */
    void registerPlaceholder(Placeholder placeholder);

    /**
     * Removes a placeholder.
     *
     * @param placeholder the placeholder string to remove.
     */
    void removePlaceholder(String placeholder);

    /**
     * Replaces placeholders in the input Message with values based on the player context.
     *
     * @param input  the input Message.
     * @param player the player context.
     * @return the Message with replaced placeholders.
     * @deprecated Use {@link #replacePlaceholder(Message, PlaceholderContext)} instead.
     */
    @Deprecated
    Message replacePlaceholder(Message input, PlayerRef player);

    /**
     * Replaces placeholders in the input Message with values based on the context.
     *
     * @param input   the input Message.
     * @param context the placeholder context.
     * @return the Message with replaced placeholders.
     */
    Message replacePlaceholder(Message input, PlaceholderContext context);

    /**
     * Interface representing a handler for replacing placeholders based on a player context.
     *
     * @deprecated Use {@link Placeholder.PlaceholderReplaceHandler} instead.
     */
    @Deprecated
    public interface replaceHandler {

        /**
         * Replaces the placeholder with the appropriate Message based on the player context.
         *
         * @param player the player context.
         * @return the Message to replace the placeholder.
         */
        Message replace(PlayerRef player);
    }
}
