package com.anotai.financeiro.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.anotai.financeiro.model.FormaDePagamento;
import com.anotai.financeiro.model.Pagamento;

public record PagamentoResponseDTO(

    Long id,
    Long idEstabelecimento,
    Long idContaFiado,
    BigDecimal valorPago,
    LocalDateTime dataPagamento,
    FormaDePagamento formapagamento,
    String descricao

) {

    public static PagamentoResponseDTO fromEntity(Pagamento pag) {
        return new PagamentoResponseDTO(
            pag.getId(), 
            pag.getEstabelecimentoId(), 
            pag.getContaFiado(), 
            pag.getValorPagamento(), 
            pag.getDataPagamento(), 
            pag.getFormaDePagamento(),
            pag.getDescricao()
        );
    }

}
