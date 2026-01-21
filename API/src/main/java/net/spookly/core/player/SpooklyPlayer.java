package net.spookly.core.player;

import java.util.List;

import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.universe.PlayerRef;

/**
 * Interface representing an online player in the Spookly system, extending SpooklyOfflinePlayer.
 */
public interface SpooklyPlayer extends SpooklyOfflinePlayer {

    /**
     * Converts the SpooklyPlayer to a Bukkit Player object.
     *
     * @return the Player object.
     */
    PlayerRef toPlayer();

    /**
     * Gets the prefix of the player.
     *
     * @return the prefix component.
     */
    String prefix();

    /**
     * Sets the prefix of the player.
     *
     * @param prefix the new prefix component.
     */
    void prefix(Message prefix);

    /**
     * Sets the prefix of the player with a sorting ID.
     *
     * @param prefix the new prefix component.
     * @param sortId the sorting ID for the prefix.
     */
    void prefix(Message prefix, Integer sortId);

//    /**
//     * Gets the chat renderer for the player.
//     *
//     * @return the chat renderer.
//     */
//    ChatRenderer getChatRenderer();

    /**
     * Gets the tab sorting ID of the player.
     *
     * @return the tab sorting ID.
     */
    Integer tabSortId();

    /**
     * Sets the active punishments for the player.
     *
     * @param punishments the list of active punishments.
     */
    void activePunishments(List<Punishment> punishments);

    /**
     * Gets the list of active punishments for the player.
     *
     * @return the list of active punishments.
     */
    List<Punishment> activePunishments();

    /**
     * Resets the name tag of the player to the default.
     */
    void resetNameTag();

    /**
     * Gets the name tag component of the player.
     *
     * @return the name tag component.
     */
    String nameTag();

    /**
     * Gets the name color of the player.
     *
     * @return the name color.
     */
    TextColor nameColor();

    /**
     * Sets the name color of the player.
     *
     * @param nameColor the new name color.
     */
    void nameColor(TextColor nameColor);

    /**
     * Kicks the player from the server.
     */
    void kick();

    /**
     * Kicks the player from the server with a specified reason.
     *
     * @param reason the reason for the kick.
     */
    void kick(PunishReason reason);

    /**
     * Updates the player file.
     */
    void updatePlayerFile();

    /**
     * Refreshes the name tag of the player.
     */
    void refreshNameTag();
}
