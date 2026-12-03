package com.anotai.anotai.repository;

import com.anotai.anotai.model.Estabelecimento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EstabelecimentoRepository extends JpaRepository<Estabelecimento, Long> {

    Optional<Estabelecimento> findByEmailEstabelecimento(String emailEstabelecimento);

    boolean existsByEmailEstabelecimento(String emailEstabelecimento);

    boolean existsByCnpj(String cnpj);
}