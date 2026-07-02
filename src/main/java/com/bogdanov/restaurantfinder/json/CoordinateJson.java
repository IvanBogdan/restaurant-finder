package com.bogdanov.restaurantfinder.json;

import com.bogdanov.restaurantfinder.model.Coordinate;
import org.springframework.boot.jackson.JacksonComponent;
import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonGenerator;
import tools.jackson.core.JsonParser;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.ValueDeserializer;
import tools.jackson.databind.ValueSerializer;

import java.text.DecimalFormat;

import static java.lang.Double.parseDouble;

@JacksonComponent
public final class CoordinateJson {

    private CoordinateJson() {
    }

    public static class Serializer extends ValueSerializer<Coordinate> {

        private static final DecimalFormat FORMAT = new DecimalFormat("0.######");

        @Override
        public void serialize(Coordinate value, JsonGenerator generator, SerializationContext context) throws JacksonException {
            generator.writeString("x=%s,y=%s".formatted(
                    FORMAT.format(value.x()),
                    FORMAT.format(value.y())));
        }
    }

    public static class Deserializer extends ValueDeserializer<Coordinate> {

        @Override
        public Coordinate deserialize(JsonParser parser,
                                      DeserializationContext context) {

            String value = parser.getValueAsString();
            String[] parts = value.split(",");
            return new Coordinate(
                    parseDouble(parts[0].substring(2)),
                    parseDouble(parts[1].substring(2)));
        }
    }
}
