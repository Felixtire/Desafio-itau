package com.desafio.itau.desafio_itau_api.repository;

import com.desafio.itau.desafio_itau_api.model.TransacaoModel;
import com.desafio.itau.desafio_itau_api.dto.TransacoesDto;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TransacaoRepository {
    private final List<TransacaoModel> transacoes = new ArrayList<>();


    public TransacaoModel saveTransacao(TransacaoModel model) {
        transacoes.add(model);
        return model;
    }


    public List<TransacaoModel> getAllTransacoes() {
        return new ArrayList<>(transacoes);
    }


    public List<TransacaoModel> deleteTransacoes() {
        transacoes.clear();
        return new ArrayList<>();
    }
}


