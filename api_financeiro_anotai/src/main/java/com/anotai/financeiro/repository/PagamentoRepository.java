package com.anotai.financeiro.repository; // Ajuste conforme o pacote base da api_anotai_financeiro

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anotai.financeiro.model.Pagamento;

public interface PagamentoRepository extends JpaRepository<Pagamento, Long> {

    // 1. Lista todos os pagamentos de uma conta fiado específica (mais recentes primeiro)
    // Funciona tanto se o atributo em Pagamento for 'ContaFiado contaFiado' quanto 'Long contaFiadoId'
    List<Pagamento> findByContaFiadoIdOrderByDataPagamentoDesc(Long contaFiadoId);

    // 2. Lista todos os pagamentos recebidos por um estabelecimento (fluxo de caixa)
    // Use esta assinatura se Pagamento tiver o atributo direto 'Long estabelecimentoId':
    List<Pagamento> findByEstabelecimentoIdOrderByDataPagamentoDesc(Long estabelecimentoId);

    // (Alternativa para o item 2: se estabelecimentoId ficar apenas dentro de ContaFiado, use:)
    // List<Pagamento> findByContaFiadoEstabelecimentoIdOrderByDataPagamentoDesc(Long estabelecimentoId);

    // 3. Busca um pagamento específico garantindo isolamento multi-tenant
    Optional<Pagamento> findByIdAndEstabelecimentoId(Long id, Long estabelecimentoId);
}