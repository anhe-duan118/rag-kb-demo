package com.example.ragkbdemo.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Map;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@TestPropertySource(properties = {
        "spring.autoconfigure.exclude=org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration"
})
class ApiControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void askReturnsStructuredLegalAnswer() throws Exception {
        mockMvc.perform(post("/api/chat/ask")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(Map.of(
                                "question", "公司要求加班但是不给加班费怎么办？"
                        ))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.category").value("加班工资"))
                .andExpect(jsonPath("$.summary").isNotEmpty())
                .andExpect(jsonPath("$.legalBasis", hasSize(1)))
                .andExpect(jsonPath("$.rightsProtectionSteps", hasSize(4)))
                .andExpect(jsonPath("$.evidenceChecklist").isArray())
                .andExpect(jsonPath("$.sources", hasSize(1)));
    }

    @Test
    void contractReviewReturnsRisks() throws Exception {
        mockMvc.perform(post("/api/contracts/review")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(Map.of(
                                "clauseText", "乙方试用期一年，试用期工资为正式工资的百分之五十。"
                        ))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.overallRiskLevel").value("HIGH"))
                .andExpect(jsonPath("$.risks", hasSize(1)))
                .andExpect(jsonPath("$.risks[0].riskType").value("试用期"));
    }

    @Test
    void feedbackCanBeSubmitted() throws Exception {
        mockMvc.perform(post("/api/feedback")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(Map.of(
                                "answerId", "answer-001",
                                "rating", "UP",
                                "comment", "回答清晰"
                        ))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true));
    }
}
