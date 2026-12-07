package com.cafeteria;

import com.cafeteria.domain.OrderStatus;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.UUID;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.startsWith;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class CafeteriaEventFlowTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldProcessOrderThroughFullEventFlow() throws Exception {
        String body = """
                {
                  "customerName": "Alan",
                  "item": "Espresso Duplo",
                  "amount": 14.50
                }
                """;

        mockMvc.perform(post("/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.status").value(OrderStatus.DELIVERED.name()))
                .andExpect(jsonPath("$.history", hasSize(5)))
                .andExpect(jsonPath("$.history[0]", startsWith("OrderPlacedEvent@")))
                .andExpect(jsonPath("$.history[1]", startsWith("OrderPaidEvent@")))
                .andExpect(jsonPath("$.history[2]", startsWith("OrderPreparingEvent@")))
                .andExpect(jsonPath("$.history[3]", startsWith("OrderReadyEvent@")))
                .andExpect(jsonPath("$.history[4]", startsWith("OrderDeliveredEvent@")));
    }

    @Test
    void shouldRejectInvalidOrderPayload() throws Exception {
        String body = """
                {
                  "customerName": "",
                  "item": "Cappuccino",
                  "amount": 0
                }
                """;

        mockMvc.perform(post("/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturnNotFoundForUnknownOrder() throws Exception {
        mockMvc.perform(get("/orders/{id}", UUID.randomUUID()))
                .andExpect(status().isNotFound());
    }
}
