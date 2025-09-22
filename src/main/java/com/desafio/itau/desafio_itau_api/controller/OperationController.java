package com.desafio.itau.desafio_itau_api.controller;

import com.desafio.itau.desafio_itau_api.model.TransacaoModel;
import com.desafio.itau.desafio_itau_api.dto.TransacoesDto;
import com.desafio.itau.desafio_itau_api.service.TransacoesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/operations")
public class OperationController {

    @Autowired
    private TransacoesService service;


    @PostMapping
    public TransacaoModel doTransacao(@RequestBody TransacaoModel dto) {
        return service.saveTransacao(dto);
    }

    @GetMapping("/statistics")
    public TransacoesDto getStatistics() {
        return service.getStatisticsTransacoes();
    }

    @DeleteMapping("/delete")
    public List<TransacaoModel> deleteTransacoes() {
        return service.deleteTransacoes();
    }
}

