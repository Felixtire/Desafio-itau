package com.desafio.itau.desafio_itau_api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransacoesDto {
    private Long count; // Número total de transações
    private BigDecimal sum; // Soma dos valores das transações
    private BigDecimal avg; // Média
    private BigDecimal min; // Valor mínimo
    private BigDecimal max; // Valor máximo


}
