package com.anotai.financeiro.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anotai.financeiro.model.Pagamento;

public interface PagamentoRepository extends JpaRepository<Pagamento, Long> {

    List<Pagamento> findByContaFiadoOrderByDataPagamentoDesc(Long contaFiado);

    List<Pagamento> findByEstabelecimentoIdOrderByDataPagamentoDesc(Long estabelecimentoId);

    Optional<Pagamento> findByIdAndEstabelecimentoId(Long id, Long estabelecimentoId);
}