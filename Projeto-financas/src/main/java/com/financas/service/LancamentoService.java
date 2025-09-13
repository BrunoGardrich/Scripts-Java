package com.financas.service;

import com.financas.model.Lancamento;
import com.financas.repository.LancamentoRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LancamentoService {
    private final LancamentoRepository repo;

    public LancamentoService(LancamentoRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public Lancamento salvar(Lancamento l) {
        return repo.save(l);
    }

    public List<Lancamento> listar() {
        return repo.findAll();
    }

    public double calcularSaldo() {
        return repo.findAll().stream()
                .mapToDouble(l -> l.getTipo().equalsIgnoreCase("RECEITA") ? l.getValor() : -l.getValor())
                .sum();
    }
}
