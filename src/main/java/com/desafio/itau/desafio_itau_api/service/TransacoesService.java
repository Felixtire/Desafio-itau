package com.desafio.itau.desafio_itau_api.service;

import com.desafio.itau.desafio_itau_api.model.TransacaoModel;
import com.desafio.itau.desafio_itau_api.dto.TransacoesDto;
import com.desafio.itau.desafio_itau_api.repository.TransacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.DoubleSummaryStatistics;
import java.util.List;

@Service
public class TransacoesService {

    @Autowired
    private TransacaoRepository repository;


    public TransacaoModel saveTransacao(TransacaoModel model) {
        return repository.saveTransacao(model);
    }

    public List<TransacaoModel> deleteTransacoes() {
        return repository.deleteTransacoes();
    }

    public TransacoesDto getStatisticsTransacoes() {
        List<TransacaoModel> transacoes = repository.getAllTransacoes();
        DoubleSummaryStatistics stats;

        if (transacoes.isEmpty()) {
            stats = new DoubleSummaryStatistics();
        } else {
            stats = transacoes.stream()
                    .mapToDouble(t -> t.valor().doubleValue())
                    .summaryStatistics();
        }

        return new TransacoesDto(
                stats.getCount(),
                BigDecimal.valueOf(stats.getSum()),
                BigDecimal.valueOf(stats.getAverage()),
                BigDecimal.valueOf(stats.getMin()),
                BigDecimal.valueOf(stats.getMax())
        );
    }
}
