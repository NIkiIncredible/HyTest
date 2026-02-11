package net.spookly.config;

import com.hypixel.hytale.codec.Codec;
import com.hypixel.hytale.codec.KeyedCodec;
import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.math.vector.Location;
import com.hypixel.hytale.math.vector.Vector3d;
import lombok.Getter;
import lombok.Setter;
import net.spookly.utils.codec.PositionCodecs;

@Getter
@Setter
public class LobbySystemConfig {
  public static final BuilderCodec<Vector3d> VECTOR_CODEC =
      BuilderCodec.builder(Vector3d.class, Vector3d::new)
          .append(
              new KeyedCodec<Double>("X", Codec.DOUBLE),
              (config, value) -> config.x = value,
              (config) -> config.x)
          .add()
          .append(
              new KeyedCodec<Double>("Y", Codec.DOUBLE),
              (config, value) -> config.y = value,
              (config) -> config.y)
          .add()
          .append(
              new KeyedCodec<Double>("Z", Codec.DOUBLE),
              (config, value) -> config.z = value,
              (config) -> config.z)
          .add()
          .build();

  public static final BuilderCodec<LobbySystemConfig> CODEC =
      BuilderCodec.builder(LobbySystemConfig.class, LobbySystemConfig::new)
          .append(
              new KeyedCodec<Vector3d>("Spawn", VECTOR_CODEC),
              (config, value) -> config.lobbySpawn = value, // Setter
              (config) -> config.lobbySpawn)
          .add() // Getter
          .append(
              new KeyedCodec<Location>("SpawnLoc", PositionCodecs.LOCATION_CODEC),
              (config, value) -> config.lobbySpawnLocation = value, // Setter
              (config) -> config.lobbySpawnLocation)
          .add() // Getter
          .build();

  private Vector3d lobbySpawn = new Vector3d();
  private Location lobbySpawnLocation = new Location();
}
