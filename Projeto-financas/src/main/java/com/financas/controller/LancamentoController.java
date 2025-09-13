package com.financas.controller;

import com.financas.model.Lancamento;
import com.financas.service.LancamentoService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/lancamentos")
public class LancamentoController {
    private final LancamentoService service;

    public LancamentoController(LancamentoService service) {
        this.service = service;
    }

    @PostMapping
    public Lancamento criar(@Valid @RequestBody Lancamento lancamento) {
        return service.salvar(lancamento);
    }

    @GetMapping
    public List<Lancamento> listar() {
        return service.listar();
    }

    @GetMapping("/saldo")
    public double saldo() {
        return service.calcularSaldo();
    }
}
