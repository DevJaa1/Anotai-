package com.anotai.anotai.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
@NoArgsConstructor
@Getter
@Table(name = "cliente")
@Setter
@AllArgsConstructor
public class Cliente {

    @Column(name = "cliente_id")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "telefone_cliente", nullable = false, length = 20)
    private String telefoneCliente;

    @Column(name = "cpf_cliente", length = 14)
    private String cpfCliente;

    @Column(name = "nome_cliente", nullable = false, length = 150)
    private String nomeCliente;

    @JoinColumn(name = "estabelecimento_id", nullable = false)
    @ManyToOne (fetch = FetchType.LAZY)
    private Estabelecimento estabelecimento;

    @Column (name = "limite_credito")
    private BigDecimal limiteCredito;

    @Builder.Default
    @Column (nullable = false)
    private Boolean ativo = true;

    @CreationTimestamp 
    private LocalDateTime criadoEm;
}
