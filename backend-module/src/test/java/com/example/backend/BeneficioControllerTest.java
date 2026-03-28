package com.example.backend;

import com.example.ejb.BeneficioEjbService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(BeneficioController.class)
class BeneficioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BeneficioRepository repository;

    @MockBean
    private BeneficioEjbService ejbService;

    @Test
    void deveRetornarStatus200AoTransferir() throws Exception {
        String json = "{\"fromId\": 1, \"toId\": 2, \"amount\": 100}";

        mockMvc.perform(post("/api/v1/beneficios/transferencia")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk());
    }
}
