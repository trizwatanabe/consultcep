package com.desafio.consultcep;

import com.desafio.consultcep.dto.CepResponse;
import com.desafio.consultcep.model.Log;
import com.desafio.consultcep.repository.LogRepository;
import com.desafio.consultcep.Application;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.ActiveProfiles;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(classes = Application.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class CepIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private LogRepository logRepository;

    @Test
    public void testConsultaCepComLogPersistido() {
        String cep = "01046925";
        String url = "http://localhost:" + port + "/consult/cep/" + cep;

        // Consulta via mock
        CepResponse response = restTemplate.getForObject(url, CepResponse.class);

        // Verifica resposta
        assertNotNull(response);
        assertEquals("Avenida Ipiranga", response.getLogradouro());

        // Verifica log no banco
        Optional<Log> log = logRepository.findAll()
            .stream()
            .filter(l -> cep.equals(l.getCep()))
            .findFirst();

        assertTrue(log.isPresent(), "O log da consulta não foi salvo.");
    }
}
