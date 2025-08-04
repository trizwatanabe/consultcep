package com.desafio.consultcep.service;

import com.desafio.consultcep.dto.CepResponse;

public interface CepService {
    CepResponse consultCep(String cep);
}
