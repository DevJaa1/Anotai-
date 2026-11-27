# 📒 Anotai! — Sistema de Controle de Fiado (Multi-Tenant)

O **Anotai!** é um microsserviço completo e responsivo para gestão de crediário próprio ("fiado") voltado para pequenos e médios estabelecimentos comerciais. O sistema substitui o tradicional caderninho de papel por um controle digital seguro, permitindo gerenciar clientes, registrar compras, abater pagamentos parciais e gerar cobranças rápidas via Pix e WhatsApp.

---

## 🚀 Principais Funcionalidades

* **Arquitetura Multi-Tenant (SaaS):** Isolamento lógico estrito por estabelecimento (`estabelecimento_id`). Cada comerciante possui seu próprio acesso, clientes e histórico financeiro totalmente isolados em um mesmo banco de dados.
* **Gestão de Clientes:** Cadastro rápido com telefone/WhatsApp, observações e visualização consolidada do saldo devedor.
* **Controle de Fiado (Estilo Conta-Corrente):**
  * Registro de compras com descrição dos itens, valor original e data prevista de pagamento.
  * Suporte a **pagamentos totais ou parciais**, recalculando o saldo devedor e atualizando o status (`ABERTO`, `PARCIAL`, `PAGO`, `ATRASADO`) automaticamente.
* **Cobrança Inteligente (Custo Zero):**
  * Geração automática de payload **Pix Copia e Cola (BR Code)** utilizando a chave Pix cadastrada pelo estabelecimento já preenchido com o saldo exato da dívida.
  * Atalho direto para envio de lembretes e cobranças pelo **WhatsApp**.
* **Painel Resumo (Dashboard):** Indicadores em tempo real de total a receber, contas em atraso e recebimentos do mês.
* **Documentação Interativa:** API totalmente documentada e testável via **Swagger UI**.

---

## 🛠️ Tecnologias Utilizadas

### Back-end (Microsserviço REST)
* **[Java 21 (LTS)](https://openjdk.org/):** Linguagem principal do projeto.
* **[Spring Boot 4.2.0](https://spring.io/projects/spring-boot):** Framework base para construção da API REST e injeção de dependências.
* **[Spring Security + JWT (JJWT)](https://spring.io/projects/spring-security):** Autenticação stateless e extração segura do contexto do estabelecimento logado.
* **[Spring Data JPA / Hibernate](https://spring.io/projects/spring-data-jpa):** Camada de persistência e mapeamento objeto-relacional.
* **[PostgreSQL 17](https://www.postgresql.org/):** Banco de dados relacional para armazenamento das entidades.
* **[Flyway](https://flywaydb.org/):** Controle de versão e migração automatizada do esquema do banco de dados.
* **[SpringDoc OpenAPI (Swagger UI)](https://springdoc.org/):** Geração automática da documentação interativa da API.
* **[Lombok](https://projectlombok.org/):** Redução de código boilerplate nas entidades e DTOs.

### Front-end (Interface Responsiva)
* **HTML5 & CSS3:** Estruturação semântica das páginas.
* **[Bootstrap 5](https://getbootstrap.com/):** Layout *Mobile-First* adaptável a computadores de caixa, tablets e smartphones.
* **JavaScript (ES6+ / Fetch API):** Consumo assíncrono da API REST e manipulação dinâmica do DOM.

### Infraestrutura e Qualidade
* **[Docker & Docker Compose](https://www.docker.com/):** Containerização do banco de dados PostgreSQL para ambiente de desenvolvimento.
* **[JUnit 5 + Mockito + H2 Database](https://junit.org/junit5/):** Testes unitários e de integração garantindo precisão nos cálculos financeiros (`BigDecimal`) e bloqueio de acesso cruzado entre estabelecimentos.

---

## 🏗️ Arquitetura e Estrutura do Projeto

```text
anotai/
├── src/
│   ├── main/
│   │   ├── java/com/anotai/api/
│   │   │   ├── config/         # Configurações de CORS, OpenAPI/Swagger e Beans
│   │   │   ├── security/       # Filtros JWT, JwtService e regras de acesso
│   │   │   ├── model/          # Entidades JPA (Estabelecimento, Cliente, ContaFiado, Pagamento)
│   │   │   ├── dto/            # Records de entrada e saída (Request/Response)
│   │   │   ├── repository/     # Repositórios JPA com filtro obrigatório por estabelecimento
│   │   │   ├── service/        # Regras de negócio, abatimentos e gerador de Pix BR Code
│   │   │   ├── controller/     # Endpoints REST documentados
│   │   │   └── exception/      # Tratamento global de exceções (@RestControllerAdvice)
│   │   └── resources/
│   │       ├── db/migration/   # Scripts SQL versionados pelo Flyway
│   │       ├── static/         # Telas HTML, CSS e JS (Login, Dashboard, Clientes)
│   │       └── application.yml # Configurações da aplicação
│   └── test/                   # Testes automatizados e validação Multi-Tenant
├── docker-compose.yml          # Subida rápida do PostgreSQL
├── GEMINI.md                   # Diretrizes arquiteturais para agentes de IA
└── pom.xml                     # Dependências Maven
