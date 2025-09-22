package com.desafio.itau.desafio_itau_api.model;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

public record TransacaoModel(BigDecimal valor, OffsetDateTime dataHora){

    public TransacaoModel(BigDecimal valor) {
        this(valor, OffsetDateTime.now());
    }

}
