package com.anotai.financeiro.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record ContaFiadoRequestDTO(

    @NotNull(message = "Id do cliente é obrigatório")
    Long clienteId,

    @NotBlank (message = "Descrição da compra é obrigatória")
    String descricao,

    @NotNull(message = "Valor deve ser informado")
    @PositiveOrZero (message = "O Valor deve ser maior que zero")
    BigDecimal valorOriginal,

    @NotNull(message = "A data da compra é obrigatória")
    LocalDate dataDaCompra,

    LocalDate dataVencimentoPagamento

    

) {

}
