package com.anotai.anotai.dto;

import java.math.BigDecimal;
import com.anotai.anotai.model.Cliente;
import java.time.LocalDateTime;

public record ClienteResponseDTO(

        Long id,
        Long estabelecimentoId,
        String cpfCliente,
        String nomeCliente,
        String telefoneCliente,
        BigDecimal limiteCreditoCliente,
        Boolean ativoCliente,
        LocalDateTime criadoEm

) {

    public static ClienteResponseDTO fromEntity(Cliente cliente) {
        return new ClienteResponseDTO(
                cliente.getId(),
                cliente.getEstabelecimento() != null ? cliente.getEstabelecimento().getId() : null,
                cliente.getCpfCliente(),
                cliente.getNomeCliente(),
                cliente.getTelefoneCliente(),
                cliente.getLimiteCredito(),
                cliente.getAtivo(),
                cliente.getCriadoEm());
    }

}
