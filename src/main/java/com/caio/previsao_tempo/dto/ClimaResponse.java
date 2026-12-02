package com.caio.previsao_tempo.dto;

public record ClimaResponse (
    String cidade,
    String regiao,
    String pais,
    double temperatura,
    double sensacaoTermica,
    int umidade,
    String condicao,
    double velocidadeVento,
        String ultimaAtualizacao
    ) {
    
}
