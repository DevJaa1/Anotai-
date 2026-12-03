package com.anotai.anotai.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anotai.anotai.model.Estabelecimento;

public interface EstabelecimentoRepository extends JpaRepository<Estabelecimento, Long> {

    Optional<Estabelecimento> findByEmailEstabelecimento(String emailEstabelecimento);

    boolean existsByEmailEstabelecimento(String emailEstabelecimento);

    boolean existsByCnpj(String cnpj);
}