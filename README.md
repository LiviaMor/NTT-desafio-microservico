[![Typing SVG](https://readme-typing-svg.demolab.com?font=Fira+Code&size=22&pause=1000&color=F30B99&width=435&lines=Desafio+NTT+Microserviços)](https://git.io/typing-svg)




Este projeto foi desenvolvido como parte do **Desafio NTT Java**, com foco em arquitetura de microserviços. Ele é composto por dois microserviços principais, integrados via **API Gateway** e registrados com **Eureka Server**.



### 🛒 Microserviço 1 — Cadastro de Produtos

Responsável por gerenciar o catálogo de produtos.

- **Funcionalidades**:
  - Cadastro de produtos com:
    - Nome
    - Descrição
    - Preço
  - Persistência de dados com **H2 Database**
- **Tecnologias**:
  - Spring Boot
  - Spring Data JPA
  - H2 Database

### 📦 Microserviço 2 — Pedidos e Estoque

Responsável por realizar pedidos e consultar o estoque via comunicação com o Microserviço 1.

- **Funcionalidades**:
  - Consulta de produtos disponíveis
  - Realização de pedidos
  - Comunicação com Microserviço 1 via REST
- **Tecnologias**:
  - Spring Boot
  - Spring Web
  - RestTemplate / Feign Client (dependendo da implementação)

## 🔗 Integração e Comunicação

- **API Gateway**: Gerencia o roteamento das requisições entre os microserviços.
- **Eureka Server**: Serviço de descoberta para registro dinâmico dos microserviços.

## 🛠️ Tecnologias e Ferramentas

| Tecnologia       | Finalidade                          |
|------------------|--------------------------------------|
| Java 21          | Linguagem principal                  |
| Spring Boot      | Framework para construção dos serviços |
| H2 Database      | Banco de dados em memória            |
| Eureka Server    | Descoberta de serviços               |
| API Gateway      | Roteamento de requisições            |
| IntelliJ IDEA    | Ambiente de desenvolvimento          |
| GitHub           | Controle de versão e dependências    |

## 🚀 Como Executar o Projeto

1. Clone o repositório:
   ```bash
   git clone https://github.com/LiviaMor/NTT-desafio-microservico.git
   ```
2. Inicie o Eureka Server.
3. Inicie o Microserviço 1.
4. Inicie o Microserviço 2.
5. Inicie o API Gateway.
6. Acesse os endpoints via Gateway.

> ⚠️ Certifique-se de que as portas configuradas nos microserviços e no Eureka Server não conflitam.

## 📚 Futuras Melhorias

- Implementação de autenticação com Spring Security
- Persistência com banco de dados relacional (ex: PostgreSQL)
- Testes automatizados com JUnit e Mockito
- Dockerização dos serviços

