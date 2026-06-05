package dev.alamh.demo.jdk_demo;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class ArithmeticControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void add_ReturnsSum() throws Exception {
        mockMvc.perform(post("/api/arithmetic/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{ \"a\": 3, \"b\": 5 }"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.operation").value("add"))
                .andExpect(jsonPath("$.a").value(3.0))
                .andExpect(jsonPath("$.b").value(5.0))
                .andExpect(jsonPath("$.result").value(8.0));
    }

    @Test
    void subtract_ReturnsDifference() throws Exception {
        mockMvc.perform(post("/api/arithmetic/subtract")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{ \"a\": 10, \"b\": 4 }"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.operation").value("subtract"))
                .andExpect(jsonPath("$.result").value(6.0));
    }

    @Test
    void multiply_ReturnsProduct() throws Exception {
        mockMvc.perform(post("/api/arithmetic/multiply")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{ \"a\": 6, \"b\": 7 }"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.operation").value("multiply"))
                .andExpect(jsonPath("$.result").value(42.0));
    }

    @Test
    void divide_ReturnsQuotient() throws Exception {
        mockMvc.perform(post("/api/arithmetic/divide")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{ \"a\": 20, \"b\": 5 }"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.operation").value("divide"))
                .andExpect(jsonPath("$.result").value(4.0));
    }

    @Test
    void divide_ByZero_ReturnsBadRequest() throws Exception {
        mockMvc.perform(post("/api/arithmetic/divide")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{ \"a\": 20, \"b\": 0 }"))
                .andExpect(status().isBadRequest());
    }
}
