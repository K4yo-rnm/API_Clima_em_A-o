package com.caio.previsao_tempo.controller;

import org.springframework.web.bind.annotation.*;

import com.caio.previsao_tempo.dto.ClimaResponse;
import com.caio.previsao_tempo.service.ClimaService;


@RestController 
@RequestMapping ("/api/clima")
public class ClimaController {
        private final ClimaService climaService;

    public ClimaController(ClimaService climaService) {
        this.climaService = climaService;
    }

    @GetMapping
    public ClimaResponse consultar(
            @RequestParam String cidade) {

        return climaService.consultarClima(cidade);
    }
}
