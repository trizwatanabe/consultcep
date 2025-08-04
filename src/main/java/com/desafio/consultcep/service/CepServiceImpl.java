package com.desafio.consultcep.service;

import com.desafio.consultcep.dto.CepResponse;
import com.desafio.consultcep.model.Log;
import com.desafio.consultcep.repository.LogRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CepServiceImpl implements CepService {

    private final RestTemplate restTemplate;
    private final LogRepository logRepository;

    @Override
    public CepResponse consultCep(String cep) {

        //String url = "https://viacep.com.br/ws/" + cep + "/json/"; // via cep
        String url = "http://localhost:8081/cep/" + cep; // mock da API externa
        CepResponse response = restTemplate.getForObject(url, CepResponse.class);

        // Log no banco
        Log log = new Log();
        log.setCep(cep);
        log.setEnderecoCompleto(response.getLogradouro() + ", " +
                                 response.getBairro() + ", " +
                                 response.getLocalidade() + " - " +
                                 response.getUf());
        log.setDataConsulta(LocalDateTime.now());

        logRepository.save(log);

        return response;
    }
}
