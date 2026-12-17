package com.anotai.anotai.dto;

import java.time.LocalDateTime;
import com.anotai.anotai.model.Estabelecimento;

public record EstabelecimentoResponseDTO(
    
    Long id,
    String nome,
    String cnpj,
    String email,
    LocalDateTime criadoEm

) {

    public static EstabelecimentoResponseDTO fromEntity(Estabelecimento estabelecimento) {
        
        return new EstabelecimentoResponseDTO(
            estabelecimento.getId(), 
            estabelecimento.getNomeEstabelecimento(), 
            estabelecimento.getCnpj(), 
            estabelecimento.getEmailEstabelecimento(), 
            estabelecimento.getCriadoEm()
        );
    }


    



}
