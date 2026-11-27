
# FiadoFácil — Sistema de Gestão de Fiado

Sistema web para registro e gerenciamento de compras fiadas em pequenos estabelecimentos comerciais.

## Sobre o projeto

O **FiadoFácil** é um projeto individual que tem como objetivo desenvolver uma aplicação web para auxiliar pequenos comerciantes no controle de compras realizadas por meio de pagamento a prazo, popularmente conhecido como "fiado".

A proposta surgiu da necessidade de oferecer uma alternativa mais organizada e segura ao controle manual de débitos, geralmente realizado em cadernos, anotações ou planilhas.

O sistema permitirá que comerciantes cadastrem clientes, registrem compras, acompanhem valores pendentes, controlem pagamentos e consultem o histórico de movimentações financeiras de cada consumidor.

## Objetivos

- Digitalizar o controle de compras fiadas.
- Facilitar o gerenciamento de clientes e seus respectivos débitos.
- Registrar compras e pagamentos de maneira organizada.
- Disponibilizar um histórico financeiro individual por cliente.
- Permitir o acompanhamento dos valores pendentes e quitados.
- Proporcionar uma interface simples e intuitiva para o comerciante.

## Funcionalidades

### 1. Gerenciamento de clientes
- [ ] Cadastro de clientes.
- [ ] Edição e atualização de informações.
- [ ] Consulta de clientes cadastrados.
- [ ] Visualização do histórico financeiro individual.
- [ ] Identificação de clientes com débitos pendentes.

### 2. Registro de compras fiadas
- [ ] Registro de novas compras.
- [ ] Associação da compra a um cliente cadastrado.
- [ ] Descrição dos produtos ou itens adquiridos.
- [ ] Registro do valor total da compra.
- [ ] Armazenamento da data e horário da movimentação.
- [ ] Atualização automática do saldo devedor do cliente.

### 3. Gerenciamento de pagamentos
- [ ] Registro de pagamentos realizados.
- [ ] Possibilidade de pagamentos parciais ou integrais.
- [ ] Atualização automática do saldo devedor.
- [ ] Histórico de pagamentos por cliente.
- [ ] Identificação de compras quitadas e pendentes.

### 4. Controle financeiro
- [ ] Consulta do total de valores pendentes.
- [ ] Visualização do total recebido.
- [ ] Identificação dos clientes com maiores débitos.
- [ ] Consulta das movimentações financeiras.
- [ ] Resumo geral das compras fiadas realizadas.

### 5. Painel administrativo
- [ ] Dashboard com indicadores financeiros.
- [ ] Quantidade de clientes cadastrados.
- [ ] Total de compras registradas.
- [ ] Total de valores em aberto.
- [ ] Total de pagamentos recebidos.

## Tecnologias

As tecnologias previstas para o desenvolvimento são:

### Backend
- Java
- Spring Boot
- Spring Data JPA
- Spring Security
- API REST

### Frontend
- HTML5
- CSS3
- JavaScript

### Banco de dados
- PostgreSQL

### Ferramentas e práticas
- Git e GitHub
- Maven
- Postman
- JUnit 5
- Mockito
- Scrum

*As tecnologias poderão ser ajustadas conforme a evolução e as necessidades técnicas do projeto.*

## Regras de negócio

1. Todo registro de compra deverá estar associado a um cliente cadastrado.
2. Cada compra deverá possuir um valor, uma data de registro e uma identificação.
3. O saldo devedor deverá ser atualizado automaticamente após cada compra.
4. O sistema deverá permitir pagamentos parciais.
5. Um pagamento não poderá ultrapassar o saldo devedor disponível.
6. Quando o valor devido for totalmente pago, a compra deverá ser identificada como quitada.
7. Todas as movimentações deverão permanecer registradas para consulta futura.
8. O sistema deverá manter um histórico individual das operações financeiras de cada cliente.

## Etapas de desenvolvimento

- [ ] **Etapa 1 — Planejamento:** levantamento de requisitos, definição das funcionalidades e regras de negócio.
- [ ] **Etapa 2 — Modelagem:** elaboração do modelo de dados e relacionamento entre entidades.
- [ ] **Etapa 3 — Backend:** desenvolvimento da API REST e implementação das regras de negócio.
- [ ] **Etapa 4 — Banco de dados:** configuração e integração com PostgreSQL.
- [ ] **Etapa 5 — Frontend:** desenvolvimento das interfaces utilizando HTML, CSS e JavaScript.
- [ ] **Etapa 6 — Integração:** comunicação entre frontend e backend.
- [ ] **Etapa 7 — Segurança:** implementação de autenticação e controle de acesso.
- [ ] **Etapa 8 — Testes:** criação e execução de testes unitários e de integração.
- [ ] **Etapa 9 — Finalização:** documentação, correções e preparação para publicação.

## Melhorias futuras

- [ ] Controle de limite de crédito por cliente.
- [ ] Geração de relatórios financeiros.
- [ ] Filtros por período e situação de pagamento.
- [ ] Notificações de débitos pendentes.
- [ ] Emissão de comprovantes de pagamentos.
- [ ] Exportação de relatórios.
- [ ] Suporte a múltiplos estabelecimentos.
- [ ] Histórico de auditoria das movimentações.

## Propósito do projeto

Mais do que desenvolver uma aplicação para registrar compras fiadas, este projeto tem como propósito aplicar conhecimentos de engenharia de software na resolução de um problema real do comércio.

Durante seu desenvolvimento, serão explorados conceitos de arquitetura de aplicações web, desenvolvimento de APIs REST, persistência de dados, regras de negócio, segurança, testes de software e integração entre frontend e backend.

---

**Status:** Em desenvolvimento.

**Tipo:** Projeto individual.
