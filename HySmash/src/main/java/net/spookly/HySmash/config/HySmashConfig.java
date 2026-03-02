package net.spookly.HySmash.config;

import com.hypixel.hytale.codec.Codec;
import com.hypixel.hytale.codec.KeyedCodec;
import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.math.vector.Location;
import lombok.Getter;
import lombok.Setter;
import net.spookly.codec.PositionCodecs;

@Getter
@Setter
public class HySmashConfig {
  public static final BuilderCodec<HySmashConfig> CODEC =
      BuilderCodec.builder(HySmashConfig.class, HySmashConfig::new)
          .append(
              new KeyedCodec<Location>("LobbySpawn", PositionCodecs.LOCATION_CODEC),
              (config, value) -> config.lobbySpawnLocation = value, // Setter
              (config) -> config.lobbySpawnLocation)
          .add() // Getter
          .append(
              new KeyedCodec<>("GameSpawn", PositionCodecs.LOCATION_ARRAY_CODEC),
              (config, value) -> config.gameSpawnLocations = value, // Setter
              (config) -> config.gameSpawnLocations)
          .add()
              .append(
                      new KeyedCodec<>("GameStartTime", Codec.INTEGER),
                      HySmashConfig::setGameStartTime,
                      HySmashConfig::getGameStartTime
              )
              .add()
          .build();

  private Location lobbySpawnLocation = new Location();
  private Location[] gameSpawnLocations = new Location[0];
  private Integer gameStartTime = 0;
}
