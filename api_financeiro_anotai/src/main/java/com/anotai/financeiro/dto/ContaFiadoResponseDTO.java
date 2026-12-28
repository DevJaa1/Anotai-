package com.anotai.financeiro.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.anotai.financeiro.model.ContaFiado;
import com.anotai.financeiro.model.StatusConta;

public record ContaFiadoResponseDTO(

        Long id,
        Long estabelecimentoId,
        Long ClienteId,
        String descricao,
        BigDecimal valorOriginal,
        BigDecimal saldoDevedor,
        LocalDate dataVencimentoDivida,
        LocalDate dataCompraFiado,
        StatusConta statusDivida

) {

    public static ContaFiadoResponseDTO fromEntity(ContaFiado entity) {
        return new ContaFiadoResponseDTO(
                entity.getId(),
                entity.getEstabelecimentoId(),
                entity.getClienteId(), 
                entity.getDescricao(), 
                entity.getValorOriginal(), 
                entity.getSaldoDevedor(), 
                entity.getDataVencimentoPagamento(), 
                entity.getDataCompraFiado(), 
                entity.getStatusDivida());
    }

}
