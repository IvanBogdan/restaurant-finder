package com.bogdanov.restaurantfinder;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import static org.hamcrest.Matchers.hasItems;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class SearchFunctionalTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void returns_restaurants_sorted_by_distance() throws Exception {
        // then
        mockMvc.perform(get("/search_locations")
                        .param("x", "4")
                        .param("y", "1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.userLocation").value("x=4,y=1"))
                .andExpect(jsonPath("$.locations").isArray())
                .andExpect(jsonPath("$.locations.length()").value(5))
                .andExpect(jsonPath("$.locations[0].distance").value("2.236068"))
                .andExpect(jsonPath("$.locations[1].distance").value("3"))
                .andExpect(jsonPath("$.locations[2].distance").value("4.123106"))
                .andExpect(jsonPath("$.locations[3].distance").value("5.385165"))
                .andExpect(jsonPath("$.locations[4].distance").value("6.708204"));
    }

    @Test
    void contains_known_restaurants() throws Exception {
        // then
        mockMvc.perform(get("/search_locations")
                        .param("x", "1")
                        .param("y", "2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.locations.length()").value(5))
                .andExpect(jsonPath("$.locations[*].id",
                        hasItems(
                                "19e1545c-8b65-4d83-82f9-7fcad4a23114",
                                "30e1545c-8b65-4d83-82f9-7fcad4a23114",
                                "19e1545c-8b65-4d83-82f9-7fcad4a23115",
                                "21e1545c-8b65-4d83-82f9-7fcad4a23114",
                                "20e1545c-8b65-4d83-82f9-7fcad4a23114")));
    }

    @Test
    void returns_empty_list_when_out_of_restaurants_range() throws Exception {
        // then
        mockMvc.perform(get("/search_locations")
                        .param("x", "0")
                        .param("y", "0"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.locations").isArray());
    }

    @Test
    void returns_bad_request_for_invalid_params() throws Exception {
        // then
        mockMvc.perform(get("/search_locations")
                        .param("x", "abc")
                        .param("y", "2"))
                .andExpect(status().isBadRequest());
    }

    @ParameterizedTest(name = "[{index}] x={0}, y={1}")
    @CsvSource({
            "0,0",
            "14,0",
            "0,10",
            "14,10"
    })
    void accepts_boundary_coordinates(String x, String y) throws Exception {
        // then
        mockMvc.perform(get("/search_locations")
                        .param("x", x)
                        .param("y", y))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.userLocation").value("x=" + x + ",y=" + y));
    }

    @ParameterizedTest(name = "[{index}] x={0}, y={1}")
    @MethodSource("invalidCoordinatePairs")
    void validates_user_coordinates(String x,
                                    String y,
                                    List<Map<String, String>> expectedErrors) throws Exception {
        // then
        mockMvc.perform(get("/search_locations")
                        .param("x", x)
                        .param("y", y))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.length()").value(expectedErrors.size()))
                .andExpect(jsonPath("$.errors[*]", hasItems(expectedErrors.toArray())));
    }

    private static Stream<Arguments> invalidCoordinatePairs() {
        return Stream.of(
                Arguments.of(
                        "-1",
                        "1",
                        List.of(Map.of("field", "x", "error", "must be greater than or equal to 0"))),
                Arguments.of(
                        "15",
                        "1",
                        List.of(Map.of("field", "x", "error", "must be less than or equal to 14"))),
                Arguments.of(
                        "1",
                        "-1",
                        List.of(Map.of("field", "y", "error", "must be greater than or equal to 0"))),
                Arguments.of(
                        "1",
                        "11",
                        List.of(Map.of("field", "y", "error", "must be less than or equal to 10"))),
                Arguments.of(
                        "-1",
                        "11",
                        List.of(
                                Map.of("field", "x", "error", "must be greater than or equal to 0"),
                                Map.of("field", "y", "error", "must be less than or equal to 10")))
        );
    }
}
