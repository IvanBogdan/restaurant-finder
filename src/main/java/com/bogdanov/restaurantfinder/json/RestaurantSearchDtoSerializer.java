package com.bogdanov.restaurantfinder.json;

import com.bogdanov.restaurantfinder.dto.RestaurantSearchDto;
import org.springframework.boot.jackson.JacksonComponent;
import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonGenerator;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.ser.std.StdSerializer;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;

@JacksonComponent
public class RestaurantSearchDtoSerializer extends StdSerializer<RestaurantSearchDto> {

    public RestaurantSearchDtoSerializer() {
        super(RestaurantSearchDto.class);
    }

    private static final DecimalFormat FORMAT;

    static {
        final var symbols = DecimalFormatSymbols.getInstance();
        symbols.setDecimalSeparator('.');
        FORMAT = new DecimalFormat("0.######", symbols);
    }

    @Override
    public void serialize(RestaurantSearchDto value, JsonGenerator generator, SerializationContext context) throws JacksonException {

        generator.writeStartObject();

        generator.writePOJOProperty("id", value.id());
        generator.writePOJOProperty("name", value.name());
        generator.writePOJOProperty("coordinate", value.coordinate());
        generator.writePOJOProperty("distance", FORMAT.format(value.distance()));

        generator.writeEndObject();
    }
}
