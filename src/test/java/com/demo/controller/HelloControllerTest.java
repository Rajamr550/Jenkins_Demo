package com.demo.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(HelloController.class)
class HelloControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testHelloEndpoint() throws Exception {
        mockMvc.perform(get("/api/hello"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.message").value("Hello from Jenkins Demo App!"))
               .andExpect(jsonPath("$.status").value("running"));
    }

    @Test
    void testHelloNameEndpoint() throws Exception {
        mockMvc.perform(get("/api/hello/Jenkins"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.message").value("Hello, Jenkins! CI/CD is working!"));
    }

    @Test
    void testVersionEndpoint() throws Exception {
        mockMvc.perform(get("/api/version"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.app").value("jenkins-demo"))
               .andExpect(jsonPath("$.version").value("1.0.0"));
    }

}
