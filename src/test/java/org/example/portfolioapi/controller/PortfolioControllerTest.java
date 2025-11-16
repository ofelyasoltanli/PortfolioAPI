package org.example.portfolioapi.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.portfolioapi.dto.PortfolioDTO;
import org.example.portfolioapi.entity.User;
import org.example.portfolioapi.repository.UserRepository;
import org.example.portfolioapi.repository.PortfolioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@SpringBootTest
@AutoConfigureMockMvc
class PortfolioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private PortfolioRepository portfolioRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ObjectMapper objectMapper;

    private User testUser;

    @BeforeEach
    void setup() {
        portfolioRepository.deleteAll();
        userRepository.deleteAll();

        testUser = new User();
        testUser.setUsername("testuser");
        testUser.setPassword("12345");
        userRepository.save(testUser);
    }

    @Test
    @WithMockUser(username = "testuser")
    void testCreatePortfolio() throws Exception {

        PortfolioDTO dto = new PortfolioDTO();
        dto.setProjects("My Projects");
        dto.setSkills("Java, Spring");
        dto.setExperience("2 years");
        dto.setEducation("Bachelor");

        mockMvc.perform(post("/api/portfolio")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.projects", is("My Projects")))
                .andExpect(jsonPath("$.skills", is("Java, Spring")));
    }

    @Test
    @WithMockUser(username = "testuser")
    void testGetAllPortfolios() throws Exception {

        mockMvc.perform(post("/api/portfolio")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"projects\":\"P1\",\"skills\":\"S1\",\"experience\":\"E1\",\"education\":\"EDU1\"}"))
                .andExpect(status().isOk());

        mockMvc.perform(get("/api/portfolio"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content", hasSize(1)));
    }

    @Test
    @WithMockUser(username = "testuser")
    void testGetPortfolioById() throws Exception {

        String response = mockMvc.perform(post("/api/portfolio")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"projects\":\"P1\",\"skills\":\"S1\",\"experience\":\"E1\",\"education\":\"EDU1\"}"))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        Long portfolioId = objectMapper.readTree(response).get("id").asLong();

        mockMvc.perform(get("/api/portfolio/" + portfolioId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.projects", is("P1")));
    }

    @Test
    @WithMockUser(username = "testuser")
    void testUpdatePortfolio() throws Exception {

        String response = mockMvc.perform(post("/api/portfolio")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"projects\":\"P1\",\"skills\":\"S1\",\"experience\":\"E1\",\"education\":\"EDU1\"}"))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        Long id = objectMapper.readTree(response).get("id").asLong();

        PortfolioDTO dto = new PortfolioDTO();
        dto.setProjects("Updated P");
        dto.setSkills("Updated S");
        dto.setExperience("New Exp");
        dto.setEducation("New Edu");

        mockMvc.perform(put("/api/portfolio/" + id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.projects", is("Updated P")));
    }

    @Test
    void testDeletePortfolio() throws Exception {

        String response = mockMvc.perform(post("/api/portfolio")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"projects\":\"P1\",\"skills\":\"S1\",\"experience\":\"E1\",\"education\":\"EDU1\"}"))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        Long id = objectMapper.readTree(response).get("id").asLong();

        mockMvc.perform(delete("/api/portfolio/" + id))
                .andExpect(status().isOk())
                .andExpect(content().string("Deleted successfully"));
    }
}