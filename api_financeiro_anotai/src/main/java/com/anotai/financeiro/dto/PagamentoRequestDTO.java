package com.anotai.financeiro.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.anotai.financeiro.model.FormaDePagamento;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record PagamentoRequestDTO(

    @NotNull(message = "O ID da Conta Fiado deve ser informada!")
    Long idContaFiado,

    @NotNull(message="O valor do pagamento deve ser informado!")
    @Positive(message = "O valor deve ser maior do que zero ( 0 )!")
    BigDecimal valorPagamento,

    FormaDePagamento formaPagamento,
    LocalDateTime dataPagamento,
    String descricao



) {



}
