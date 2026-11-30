package com.anotai.anotai.model;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table (name = "estabelecimento")
@Getter
@Setter 
@Builder 
@NoArgsConstructor 
@AllArgsConstructor 
public class Estabelecimento {

    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, length = 18)
    private String cnpj;
    
    @Column (name = "nome_estabelecimento",nullable = false, length = 150)
    private String nomeEstabelecimento;

    @Column (name="email_estabelecimento",nullable = false, length = 150, unique = true)
    private String emailEstabelecimento;

    @Column (name = "senha_hash", nullable = false)
    private String senhaHash;
    
    @Column (name = "chave_pix", length = 150)
    private String chavePix;

    @CreationTimestamp 
    @Column (name = "criado_em", nullable = false, updatable = false)
    private LocalDateTime criadoEm;



    

}
