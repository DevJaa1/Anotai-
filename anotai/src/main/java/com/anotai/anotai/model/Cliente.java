package com.anotai.anotai.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Builder 
@NoArgsConstructor 
@Getter 
@Setter 
@AllArgsConstructor 
public class Cliente {

    @Column (name = "cliente_id")
    @Id 
    @GeneratedValue (strategy= GenerationType.IDENTITY)
    private String id;


    @Column (name = "cpf_cliente",nullable = false)
    
    private String cpfCliente;


    @Column (name = "nome_cliente", nullable = false)
    private String nomeCliente;



}
