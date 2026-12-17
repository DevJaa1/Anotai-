package com.anotai.anotai.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record ClienteResquestDTO(

    @NotNull(message = "O ID do estabelecimento é obrigatório\"")
    Long estabelecimentId,
    
    @NotBlank(message = "Nome do cliente deve ser informado!")
    String nomeCliente,
    
    @NotBlank(message = "Telefone é Obrigatório")
    String telefoneCliente,
    
    @NotBlank(message = "Cpf do cliente deve ser informado")
    String cpfCliente,

    @PositiveOrZero (message = "O valor de limite de crédito deve ser positivo")
    BigDecimal limiteCreditoCliente

) {


}
