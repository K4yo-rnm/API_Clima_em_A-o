package com.caio.previsao_tempo.controller;

import com.caio.previsao_tempo.dto.ClimaResponse;
import com.caio.previsao_tempo.service.ClimaService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestClientException;

@Controller
public class HomeController {

    private final ClimaService climaService;

    public HomeController(ClimaService climaService) {
        this.climaService = climaService;
    }

    @GetMapping("/")
    public String home(
            @RequestParam(required = false) String cidade,
            Model model) {

        model.addAttribute("cidade", cidade);

        if (cidade != null && !cidade.isBlank()) {
            try {
                ClimaResponse clima = climaService.consultarClima(cidade);

                model.addAttribute("clima", clima);

            } catch (RestClientException e) {
                model.addAttribute(
                        "erro",
                        "Não foi possível consultar essa cidade. Verifique o nome e tente novamente.");
            }
        }

        return "index";
    }
}
