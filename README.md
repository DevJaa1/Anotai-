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
* **Documentação Interativa:** API totalmente documentada e testável via **Swagger UI** e **Postman**.

---

## 🛠️ Tecnologias

### Backend
- **Java 25 (LTS)**
- **Spring Boot 4.2.0**
- **Spring Web** (construção de endpoints e comunicação HTTP)
- **Spring Data JPA** (persistência e mapeamento objeto-relacional)
- **Spring Security**
- **JWT (JSON Web Token)**
- **API REST** (arquitetura desacoplada baseada em JSON)

### Segurança e autenticação
- **Spring Security:** gerenciamento de autenticação, autorização e isolamento de rotas por estabelecimento.
- **JWT:** geração e utilização de tokens stateless carregando o identificador do estabelecimento (`estabelecimento_id`).
- **Token Validation:** validação de assinatura, integridade e expiração dos tokens em cada requisição.
- **BCrypt:** criptografia e armazenamento seguro das senhas dos estabelecimentos.

### Frontend
- **HTML5** (estruturação semântica das telas)
- **CSS3** (estilização responsiva *Mobile-First* com suporte a Bootstrap 5)
- **JavaScript** (consumo assíncrono da API REST via Fetch API e manipulação dinâmica da interface)

### Banco de dados
- **PostgreSQL** (armazenamento relacional com versionamento de schema via Flyway)

### Testes
- **JUnit 5**
- **Mockito**
- **Testes unitários** (validação de regras de negócio, cálculos financeiros com `BigDecimal` e geração de Pix)
- **Testes de integração** (validação de fluxos completos da API e bloqueio de acesso cruzado entre estabelecimentos)

### Ferramentas e práticas
- **Git e GitHub** (controle de versão e hospedagem do código-fonte)
- **Maven** (gerenciamento de dependências e automação de build)
- **Postman** (testes manuais, validação de contratos e organização de coleções da API)
- **Scrum (Metodologia Ágil)** (desenvolvimento incremental organizado por sprints/blocos funcionais)

---

## 🏗️ Arquitetura e Estrutura do Projeto

```text
anotai/
├── src/
│   ├── main/
│   │   ├── java/com/anotai/api/
│   │   │   ├── config/         # Configurações de CORS, OpenAPI/Swagger e Beans
│   │   │   ├── security/       # Filtros JWT, Token Validation e regras de acesso
│   │   │   ├── model/          # Entidades JPA (Estabelecimento, Cliente, ContaFiado, Pagamento)
│   │   │   ├── dto/            # Records de entrada e saída (Request/Response)
│   │   │   ├── repository/     # Repositórios JPA com filtro obrigatório por estabelecimento
│   │   │   ├── service/        # Regras de negócio, abatimentos e gerador de Pix BR Code
│   │   │   ├── controller/     # Endpoints REST documentados
│   │   │   └── exception/      # Tratamento global de exceções (@RestControllerAdvice)
│   │   └── resources/
│   │       ├── db/migration/   # Scripts SQL versionados pelo Flyway
│   │       ├── static/         # Telas HTML5, CSS3 e JavaScript (Login, Dashboard, Clientes)
│   │       └── application.yml # Configurações
