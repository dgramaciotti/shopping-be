package com.example.shopping.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.example.shopping.repository.ShoppingItemRepository;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ShoppingItemControllerIT {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ShoppingItemRepository repository;

    @BeforeEach
    void setup() {
        repository.deleteAll();
    }

    @Test
    void testGetAllItems_emptyList() throws Exception {
        mockMvc.perform(get("/api/items"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    @Test
    void testCreateAndGetItem() throws Exception {
        String itemJson = """
                {
                  "name": "Milk",
                  "price": 3,
                  "quantity": 2,
                  "category": "Dairy"
                }
                """;

        mockMvc.perform(post("/api/items")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(itemJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.name").value("Milk"))
                .andExpect(jsonPath("$.quantity").value(2))
                .andExpect(jsonPath("$.price").value(3))
                .andExpect(jsonPath("$.cost").value(6));

        mockMvc.perform(get("/api/items"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Milk"));
    }

    @Test
    void testUpdateItem() throws Exception {
        String itemJson = """
                {
                  "name": "Milk",
                  "price": 3,
                  "quantity": 2,
                  "category": "Dairy"
                }
                """;

        String response = mockMvc.perform(post("/api/items")
                .contentType(MediaType.APPLICATION_JSON)
                .content(itemJson))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();

        Number id = com.jayway.jsonpath.JsonPath.read(response, "$.id");

        String updatedJson = """
                {
                  "name": "Bread",
                  "price": 5,
                  "quantity": 3
                }
                """;

        mockMvc.perform(put("/api/items/" + id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updatedJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.name").value("Bread"))
                .andExpect(jsonPath("$.quantity").value(3))
                .andExpect(jsonPath("$.price").value(5))
                .andExpect(jsonPath("$.cost").value(15));
    }
    @Test
    void testUpdateItem_notFound() throws Exception {
        String updatedJson = """
                {
                  "name": "Bread",
                  "quantity": 3
                }
                """;

        mockMvc.perform(put("/api/items/999")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updatedJson))
                .andExpect(status().isNotFound());
    }

    @Test
    void testDeleteItem() throws Exception {
        String itemJson = """
                {
                  "name": "Eggs",
                  "quantity": 12
                }
                """;

        String response = mockMvc.perform(post("/api/items")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(itemJson))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();

        Number id = com.jayway.jsonpath.JsonPath.read(response, "$.id");

        mockMvc.perform(delete("/api/items/" + id))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/items/" + id))
                .andExpect(status().isNotFound());
    }
}
