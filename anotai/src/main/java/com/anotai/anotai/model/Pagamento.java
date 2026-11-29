package com.anotai.anotai.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
@Table (name = "Pagamentos") 
@Getter 
@Setter 

public class Pagamento {

    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long idPagamento;

    @Column (name = "pagamentos", nullable = false, precision = 10, scale = 2)
    private BigDecimal valorPagamento;

    @Column (name = "data_pagamento", nullable = false,updatable = false)
    @CreationTimestamp 
    private LocalDateTime dataPagamento;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn (name = "estabelecimento")
    private Estabelecimento estabelecimento;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn (name = "conta_fiado")
    private ContaFiado contaFiado;

    @Enumerated (EnumType.STRING)
    @Column (name = "forma_pagamento", nullable = false, length = 40)
    private FormaDePagamento formaDePagamento;

}
