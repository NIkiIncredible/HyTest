package net.spookly.config;

public class BingoConfig {

  TeamConfig teamConfig;

  public static class TeamConfig {
    public Integer teamSize;
    public Integer teamAmount;
  }

  public static class GameConfig {
    public Integer maxGameDuration;
    public Integer worldSize;
    public Integer playerSpawnRadius;
    public Integer itemsToFind;
  }

  public static class LobbyConfig {
    public Integer lobbyDuration;
    public Integer minPlayers;
  }
}
