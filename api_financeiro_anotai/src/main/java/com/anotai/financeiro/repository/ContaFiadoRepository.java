package com.anotai.financeiro.repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.anotai.financeiro.model.ContaFiado;
import com.anotai.financeiro.model.StatusConta;

public interface ContaFiadoRepository extends JpaRepository<ContaFiado, Long>{

    //Listar todas as contas do estabelecimento
    List<ContaFiado> findByEstabelecimentoId(Long id);
    //Listar extrato de contas de um cliente dentro de um estabelecimento
    List<ContaFiado> findByClienteIdAndEstabelecimentoId(Long clienteId, Long estabelecimentoId );
    //Buscar uma conta especifica 
    Optional<ContaFiado> findByIdAndEstabelecimentoId(Long id, Long estabelecimentoId);
    //filtrar contas por status 
    List<ContaFiado> findByEstabelecimentoIdAndStatus(Long estabelecimentoId, StatusConta status);

    @Query("""
           SELECT COALESCE(SUM(c.valorTotal - c.valorPago), 0)
           FROM ContaFiado c
           WHERE c.clienteId = :clienteId
             AND c.estabelecimentoId = :estabelecimentoId
             AND c.status <> com.anotai.financeiro.model.StatusConta.PAGA
           """)
    BigDecimal somarSaldoDevedorPorCliente(
            @Param("clienteId") Long clienteId,
            @Param("estabelecimentoId") Long estabelecimentoId
    );


}
