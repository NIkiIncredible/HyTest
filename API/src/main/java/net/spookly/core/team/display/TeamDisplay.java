package net.spookly.core.team.display;

import java.awt.*;

import com.hypixel.hytale.server.core.Message;

/**
 * Interface representing the display properties of a team in the Spookly system.
 */
public interface TeamDisplay {

    /**
     * Sets the icon for the team display.
     *
     * @param icon the icon component.
     */
    void setIcon(Message icon);

    /**
     * Gets the icon for the team display.
     *
     * @return the icon component.
     */
    Message getIcon();

    /**
     * Sets the prefix for the team display.
     *
     * @param prefix the prefix component.
     */
    void setPrefix(Message prefix);

    /**
     * Gets the prefix for the team display.
     *
     * @return the prefix component.
     */
    Message getPrefix();

    /**
     * Sets the color for the team display.
     *
     * @param color the text color.
     */
    void setColor(Color color);

    /**
     * Gets the color for the team display.
     *
     * @return the text color.
     */
    Color getColor();
}
