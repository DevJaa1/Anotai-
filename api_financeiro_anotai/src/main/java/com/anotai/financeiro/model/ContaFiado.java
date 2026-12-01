package com.anotai.financeiro.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "conta_fiado")
public class ContaFiado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @JoinColumn(name = "estabelecimento_id", nullable = false)
    private Long estabelecimentoId;

    @JoinColumn(name = "cliente_id", nullable = false)
    private Long clienteId;

    @Column(length = 255, nullable = false)
    private String descricao;

    @Column(name = "valor_original", nullable = false, precision = 10, scale = 2)
    private BigDecimal valorOriginal;

    @Column(name = "saldo_devedor", nullable = false, precision = 10, scale = 2)
    private BigDecimal saldoDevedor;

    @Column(name = "data_compra", nullable = false)
    private LocalDate dataCompraFiado;

    @Column(name = "data_prevista_pagamento", nullable = false)
    private LocalDate dataVencimentoPagamento;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private StatusConta statusDivida = StatusConta.ABERTO;

}
