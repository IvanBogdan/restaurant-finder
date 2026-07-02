package com.bogdanov.restaurantfinder;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Map;

import static java.util.UUID.randomUUID;
import static org.hamcrest.Matchers.hasItems;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class RestaurantsFunctionalTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void returns_restaurant_details() throws Exception {
        // given
        var id = "19e1545c-8b65-4d83-82f9-7fcad4a23114";

        // then
        mockMvc.perform(get("/location/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id))
                .andExpect(jsonPath("$.name").value("Mantra Restaurant"))
                .andExpect(jsonPath("$.coordinate").value("x=2,y=2"))
                .andExpect(jsonPath("$.openningHours").value("10:00AM-10:00PM"))
                .andExpect(jsonPath("$.image").value("https://tinyurl.com"));
    }

    @Test
    void returns_not_found_error() throws Exception {
        // given
        var id = randomUUID();

        // then
        mockMvc.perform(get("/location/{id}", id))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.errors.length()").value(1))
                .andExpect(jsonPath("$.errors[*]",
                        hasItems(
                                Map.of("error", "Restaurant is not found: " + id))));
    }
}
