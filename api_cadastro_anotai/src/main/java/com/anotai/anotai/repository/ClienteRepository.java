package com.anotai.anotai.repository;

import com.anotai.anotai.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    List<Cliente> findByEstabelecimentoIdAndAtivoTrue(Long estabelecimentoId);

    List<Cliente> findByEstabelecimentoId(Long estabelecimentoId);

    Optional<Cliente> findByIdAndEstabelecimentoId(Long id, Long estabelecimentoId);

    boolean existsByCpfClienteAndEstabelecimentoId(String cpfCliente, Long estabelecimentoId);
}