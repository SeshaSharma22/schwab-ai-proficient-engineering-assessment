package com.schwab.courseregistration.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class EnrollmentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void enrollEndpointReturnsBadRequestForMissingStudentId() throws Exception {
        mockMvc.perform(post("/courses/JAVA-101/enroll")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"studentName\":\"Test Student\","
                        + "\"prerequisiteCompleted\":true}"))
                .andExpect(status().isBadRequest());
    }
}
