package com.desafio.consultcep.controller;

import com.desafio.consultcep.dto.CepResponse;
import com.desafio.consultcep.service.CepService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/consult/cep")
@RequiredArgsConstructor
public class Controller {

    private final CepService cepService;

    @GetMapping("/{cep}")
    public CepResponse getCep(@PathVariable String cep) {
        return cepService.consultCep(cep);
    }
}
