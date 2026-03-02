package net.spookly.core.team;

import com.hypixel.hytale.event.IEvent;
import lombok.NonNull;


public abstract class TeamEvent implements IEvent<Team> {
    protected Team team;

    public TeamEvent(@NonNull final Team who) {
        team = who;
    }

    /**
     * Returns the team involved in this event
     *
     * @return Team who is involved in this event
     */
    @NonNull
    public final Team getTeam() {
        return team;
    }
}
