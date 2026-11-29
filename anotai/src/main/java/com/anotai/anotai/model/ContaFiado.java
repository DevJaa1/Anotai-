package com.anotai.anotai.model;

import org.hibernate.annotations.Collate;
import org.hibernate.annotations.ManyToAny;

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
@AllArgsConstructor 
@NoArgsConstructor 
@Getter 
@Setter 
public class ContaFiado {

    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long idContaFiado;

    @JoinColumn 
    @ManyToOne (fetch = FetchType.LAZY)
    private Estabelecimento estabelecimento;

    @JoinColumn 
    @ManyToOne (fetch = FetchType.LAZY)
    private Cliente cliente;

    @Column (name = "descricao")
    private String descricao;
    
     


}
