package net.spookly.manager;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;


import net.spookly.phase.GamePhase;
import net.spookly.phase.GamePhaseLastException;
import net.spookly.phase.GamePhaseManager;
import net.spookly.phase.GamePhaseNotRegisteredException;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public class GamePhaseManagerImpl implements GamePhaseManager {

    private Map<String, GamePhase> gamePhases = new LinkedHashMap<>();

    public void registerPhase(@Nonnull String name, @Nonnull GamePhase gamePhase) {
        gamePhases.put(name, gamePhase);
    }

    @Nullable
    public GamePhase getCurrentPhase() {
        if(gamePhases.isEmpty()) {
            return null;
        }
        try {
            return gamePhases.values().iterator().next();
        } catch (NoSuchElementException e) {
            return null;
        }
    }

    public void startPhase(@Nonnull String name, @Nonnull Integer count) {
        GamePhase gamePhase = gamePhases.get(name);
        if (gamePhase != null) {
            gamePhase.counter(count);
            gamePhase.startPhase();
        } else {
            throw new GamePhaseNotRegisteredException("Game Phase with name " + name + " is not registered.");
        }
    }

    public void endPhase(@Nonnull String name) {
        GamePhase gamePhase = gamePhases.get(name);
        if (gamePhase != null) {
            gamePhase.endPhase();
        } else {
            throw new GamePhaseNotRegisteredException("Game Phase with name " + name + " is not registered.");
        }
    }

    public void continueToNextPhase() {
        Map.Entry<String, GamePhase> currentGamePhase = gamePhases.entrySet().iterator().next();
        currentGamePhase.getValue().endPhase();
        gamePhases.remove(currentGamePhase.getKey());

        if(gamePhases.isEmpty()) {
            throw new GamePhaseLastException("No Game Phase to continue to.");
        }
        Map.Entry<String, GamePhase> newCurrentPhase = gamePhases.entrySet().iterator().next();
        newCurrentPhase.getValue().startPhase();
    }
}