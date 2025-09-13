package com.financas.repository;

import com.financas.model.Lancamento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LancamentoRepository extends JpaRepository<Lancamento, Long> {
     List<Lancamento> findAllByUsuarioId(Long userId);
     List<Lancamento> findAllByTipoAndUsuarioId(String tipo, Long userId);
}
