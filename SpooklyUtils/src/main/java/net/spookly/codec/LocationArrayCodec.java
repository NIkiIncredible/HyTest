package net.spookly.codec;

import com.hypixel.hytale.codec.Codec;
import com.hypixel.hytale.codec.ExtraInfo;
import com.hypixel.hytale.codec.RawJsonCodec;
import com.hypixel.hytale.math.vector.Location;
import com.hypixel.hytale.codec.schema.SchemaContext;
import com.hypixel.hytale.codec.schema.config.ArraySchema;
import com.hypixel.hytale.codec.schema.config.Schema;
import com.hypixel.hytale.codec.util.RawJsonReader;
import org.bson.BsonArray;
import org.bson.BsonValue;

import javax.annotation.Nonnull;
import java.io.IOException;
import java.util.Arrays;

public class LocationArrayCodec implements Codec<Location[]>, RawJsonCodec<Location[]> {
    public static final Location[] EMPTY_LOCATION_ARRAY = new Location[0];

    private static final RawJsonCodec<Location> LOCATION_JSON_CODEC = resolveLocationJsonCodec();

    @SuppressWarnings("unchecked")
    private static RawJsonCodec<Location> resolveLocationJsonCodec() {
        if (PositionCodecs.LOCATION_CODEC instanceof RawJsonCodec<?> rawJsonCodec) {
            return (RawJsonCodec<Location>) rawJsonCodec;
        }
        throw new IllegalStateException("PositionCodecs.LOCATION_CODEC must implement RawJsonCodec<Location>");
    }

    public Location[] decode(@Nonnull BsonValue bsonValue, ExtraInfo extraInfo) {
        BsonArray array = bsonValue.asArray();
        Location[] locations = new Location[array.size()];

        for(int i = 0; i < locations.length; ++i) {
            locations[i] = PositionCodecs.LOCATION_CODEC.decode(array.get(i), extraInfo);
        }

        return locations;
    }

    @Nonnull
    public BsonValue encode(@Nonnull Location[] locations, ExtraInfo extraInfo) {
        BsonArray array = new BsonArray();

        for(int i = 0; i < locations.length; ++i) {
            array.add(PositionCodecs.LOCATION_CODEC.encode(locations[i], extraInfo));
        }

        return array;
    }

    public Location[] decodeJson(@Nonnull RawJsonReader reader, ExtraInfo extraInfo) throws IOException {
        reader.expect('[');
        reader.consumeWhiteSpace();
        if (reader.tryConsume(']')) {
            return EMPTY_LOCATION_ARRAY;
        } else {
            int i = 0;
            Location[] arr = new Location[10];

            while(true) {
                if (i == arr.length) {
                    Location[] temp = new Location[i + 1 + (i >> 1)];
                    System.arraycopy(arr, 0, temp, 0, i);
                    arr = temp;
                }

                arr[i++] = LOCATION_JSON_CODEC.decodeJson(reader, extraInfo);
                reader.consumeWhiteSpace();
                if (reader.tryConsumeOrExpect(']', ',')) {
                    if (arr.length == i) {
                        return arr;
                    }

                    return Arrays.copyOf(arr, i);
                }

                reader.consumeWhiteSpace();
            }
        }
    }

    @Nonnull
    public Schema toSchema(@Nonnull SchemaContext context) {
        ArraySchema s = new ArraySchema();
        s.setItem(PositionCodecs.LOCATION_CODEC.toSchema(context));
        return s;
    }
}
