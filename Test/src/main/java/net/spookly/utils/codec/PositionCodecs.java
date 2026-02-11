package net.spookly.utils.codec;

import com.hypixel.hytale.codec.Codec;
import com.hypixel.hytale.codec.KeyedCodec;
import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.math.vector.*;
import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.universe.world.World;
import java.util.UUID;
import javax.annotation.Nullable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

public class PositionCodecs {

  public static final BuilderCodec<Vector3d> VECTOR_3D_CODEC =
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

  public static final BuilderCodec<Vector3f> VECTOR_3F_CODEC =
      BuilderCodec.builder(Vector3f.class, Vector3f::new)
          .append(
              new KeyedCodec<Float>("X", Codec.FLOAT),
              (config, value) -> config.x = value,
              (config) -> config.x)
          .add()
          .append(
              new KeyedCodec<Float>("Y", Codec.FLOAT),
              (config, value) -> config.y = value,
              (config) -> config.y)
          .add()
          .append(
              new KeyedCodec<Float>("Z", Codec.FLOAT),
              (config, value) -> config.z = value,
              (config) -> config.z)
          .add()
          .build();

  public static final BuilderCodec<Location> LOCATION_CODEC =
      BuilderCodec.builder(Location.class, Location::new)
          .append(
              new KeyedCodec<Vector3d>("Position", VECTOR_3D_CODEC),
              Location::setPosition, // Setter
              Location::getPosition) // Getter
          .add()
          .append(
              new KeyedCodec<Vector3f>("Rotation", VECTOR_3F_CODEC),
              Location::setRotation,
              Location::getRotation)
          .add()
          .append(
              new KeyedCodec<String>("World", Codec.STRING), Location::setWorld, Location::getWorld)
          .add()
          .build();

  public static final BuilderCodec<ConfigPosition> CODEC =
      BuilderCodec.builder(ConfigPosition.class, ConfigPosition::new)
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
          .append(
              new KeyedCodec<Float>("Yaw", Codec.FLOAT),
              (config, value) -> config.yaw = value,
              (config) -> config.yaw)
          .add()
          .append(
              new KeyedCodec<Float>("Pitch", Codec.FLOAT),
              (config, value) -> config.pitch = value,
              (config) -> config.pitch)
          .add()
          .append(
              new KeyedCodec<Float>("Roll", Codec.FLOAT),
              (config, value) -> config.roll = value,
              (config) -> config.roll)
          .add()
          .append(
              new KeyedCodec<String>("World", Codec.STRING),
              (config, value) -> config.world = value,
              (config) -> config.world)
          .add()
          .build();

  @Data
  @AllArgsConstructor
  @NoArgsConstructor
  public static class ConfigPosition {
    Double x;
    Double y;
    Double z;
    Float yaw;
    Float pitch;
    Float roll;
    @Nullable String world;

    public Vector3d toVector3d() {
      return new Vector3d(x, y, z);
    }

    public Vector3f toVector3f() {
      return new Vector3f(pitch, yaw, roll);
    }

    public Transform toTransform() {
      return new Transform(x, y, z, pitch, yaw, roll);
    }

    @Nullable
    public World toWorld() {
      if (world == null) {
        return null;
      }
      return Universe.get().getWorld(UUID.fromString(world));
    }

    public ConfigPosition create(Transform transform, @Nullable World world) {
      Vector3d position = transform.getPosition();
      Vector3f rotation = transform.getRotation();
      String worldName = world == null ? null : world.getName();
      return new ConfigPosition(
          position.x, position.y, position.z, rotation.x, rotation.y, rotation.z, worldName);
    }
  }
}
