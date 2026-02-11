package net.spookly.LobbySystem.config;

import com.hypixel.hytale.codec.KeyedCodec;
import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.math.vector.Location;
import lombok.Getter;
import lombok.Setter;
import net.spookly.codec.PositionCodecs;

@Getter
@Setter
public class LobbySystemConfig {
  public static final BuilderCodec<LobbySystemConfig> CODEC =
      BuilderCodec.builder(LobbySystemConfig.class, LobbySystemConfig::new)
          .append(
              new KeyedCodec<Location>("SpawnLoc", PositionCodecs.LOCATION_CODEC),
              (config, value) -> config.lobbySpawnLocation = value, // Setter
              (config) -> config.lobbySpawnLocation)
          .add() // Getter
          .build();

  private Location lobbySpawnLocation = new Location();
}
