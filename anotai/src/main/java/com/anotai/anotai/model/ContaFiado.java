package com.anotai.anotai.model;

import java.math.BigDecimal;
import java.time.LocalDate;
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
@Getter 
@Setter 
@Table (name = "conta_fiado")
public class ContaFiado {

    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    @Column (name = "id")
    private Long contafiadoId;

    @JoinColumn (name = "estabelecimento_id", nullable = false)
    @ManyToOne (fetch = FetchType.LAZY, optional = false)
    private Estabelecimento estabelecimento;

    @JoinColumn (name = "cliente_id", nullable = false)
    @ManyToOne (fetch = FetchType.LAZY, optional = false)
    private Cliente cliente;

    @Column (length = 255)
    private String descricao;

    @Column (name = "valor_original", nullable = false, precision = 10, scale = 2)
    private BigDecimal valorOriginal;

    @Column (name="valor_restante", nullable = false, precision = 10, scale = 2)
    private BigDecimal valorRestante;

    @Column (name = "data_fiado", nullable = false)
    private LocalDate dataCompraFiado;

    @Column (name = "data_vencimento")
    private LocalDate dataVencimentoPagamento;
    
    @CreationTimestamp
    @Column (updatable = false, name = "criado_em", nullable = false) 
    private LocalDateTime criadoEm;

    @Builder.Default
    @Enumerated (EnumType.STRING)
    @Column (name = "status_divida",nullable = false, length = 20)
    private StatusConta statusDivida = StatusConta.ABERTO;


}
