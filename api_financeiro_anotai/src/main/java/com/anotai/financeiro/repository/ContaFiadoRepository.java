package com.anotai.financeiro.repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.anotai.financeiro.model.ContaFiado;
import com.anotai.financeiro.model.StatusConta;

public interface ContaFiadoRepository extends JpaRepository<ContaFiado, Long> {

    List<ContaFiado> findByEstabelecimentoId(Long estabelecimentoId);

    List<ContaFiado> findByClienteIdAndEstabelecimentoId(Long clienteId, Long estabelecimentoId);

    Optional<ContaFiado> findByIdAndEstabelecimentoId(Long id, Long estabelecimentoId);

    // Atributo na entidade chama-se 'statusDivida'
    List<ContaFiado> findByEstabelecimentoIdAndStatusDivida(Long estabelecimentoId, StatusConta statusDivida);

    // Soma diretamente o campo 'saldoDevedor' filtrando 'statusDivida <> StatusConta.PAGO'
    @Query("""
           SELECT COALESCE(SUM(c.saldoDevedor), 0)
           FROM ContaFiado c
           WHERE c.clienteId = :clienteId
             AND c.estabelecimentoId = :estabelecimentoId
             AND c.statusDivida <> com.anotai.financeiro.model.StatusConta.PAGO
           """)
    BigDecimal somarSaldoDevedorPorCliente(
            @Param("clienteId") Long clienteId,
            @Param("estabelecimentoId") Long estabelecimentoId
    );
}