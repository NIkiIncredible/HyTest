package net.spookly.codec;

import java.util.UUID;
import javax.annotation.Nullable;

import com.hypixel.hytale.codec.Codec;
import com.hypixel.hytale.codec.KeyedCodec;
import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.math.vector.Location;
import com.hypixel.hytale.math.vector.Vector3d;
import com.hypixel.hytale.math.vector.Vector3f;
import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.universe.world.World;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

public class PositionCodecs {

  public static final LocationArrayCodec LOCATION_ARRAY_CODEC = new LocationArrayCodec();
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

}
