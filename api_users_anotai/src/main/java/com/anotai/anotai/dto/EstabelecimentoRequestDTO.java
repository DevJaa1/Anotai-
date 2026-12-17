package com.anotai.anotai.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record EstabelecimentoRequestDTO(

    @NotBlank(message = "Nome do estabelecimento é obrigatório")
    String nome,

    @NotBlank(message = "Cnpj do estabelecimento é obrigatório")
    @Size(min = 14, max = 18, message = "Cnpj inválido")
    String cnpj,

    @NotBlank(message = "Email é obrigatório")
    @Email(message = "Formato de email incorreto")
    String email,

    @NotBlank(message = "Senha é obrigatória")
    @Size(min = 6, message = "senha deve ter no mínimo 6 caracteres")
    String senha

) {


}
