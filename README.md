# API REST – Baozi Store

Projeto desenvolvido para a disciplina **Desenvolvimento Web Back-End** (UNINTER – Centro Universitário Internacional, Profa. Luciane Kanashiro, Me.).

- **Aluna:** Ligia Maria Possati de Souza
- **RU:** 5585706

## Sobre o Projeto

A **Baozi Store** é uma pequena loja que vende pão chinês (baozi). Esta API REST foi criada em **Java com Spring Boot**, seguindo o padrão arquitetural **MVC do Spring** e utilizando **Spring Data JPA** com banco de dados relacional **MySQL**, para gerenciar o cadastro de **clientes**, **produtos** e **pedidos**.

## Tecnologias Utilizadas

- Java
- Spring Boot (Spring Web)
- Spring Data JPA / Hibernate
- MySQL
- Maven
- Postman (testes dos endpoints)

## Arquitetura do Projeto

```text
src/main/java/com/baozistore/api_baozi_store/
├── ApiBaoziStoreApplication.java
├── model/
│   ├── Cliente.java
│   ├── Produto.java
│   └── Pedido.java
├── repository/
│   ├── ClienteRepository.java
│   ├── ProdutoRepository.java
│   └── PedidoRepository.java
└── controller/
    ├── ClienteController.java
    ├── ProdutoController.java
    └── PedidoController.java
```

## Entidades

- **Cliente:** `id` (`Long`), `nome` (`String`), `clienteDesde` (`LocalDate`)
- **Produto:** `id` (`Long`), `nome` (`String`), `preco` (`BigDecimal`), `estoque` (`Boolean`)
- **Pedido:** `id` (`Long`), `clienteId` (`Long`), `produtoId` (`Long`), `quantidade` (`Integer`)

## Endpoints REST

| Entidade | Método | Rota | Descrição |
| :--- | :--- | :--- | :--- |
| Cliente | `POST` | `/clientes` | Cadastra um novo cliente |
| Cliente | `GET` | `/clientes` | Lista todos os clientes |
| Cliente | `GET` | `/clientes/{id}` | Consulta um cliente por ID |
| Cliente | `DELETE` | `/clientes/{id}` | Remove um cliente por ID |
| Produto | `POST` | `/produtos` | Cadastra um novo produto |
| Produto | `GET` | `/produtos` | Lista todos os produtos |
| Produto | `GET` | `/produtos/{id}` | Consulta um produto por ID |
| Produto | `DELETE` | `/produtos/{id}` | Remove um produto por ID |
| Pedido | `POST` | `/pedidos` | Registra um novo pedido |
| Pedido | `GET` | `/pedidos` | Lista todos os pedidos |
| Pedido | `GET` | `/pedidos/{id}` | Consulta um pedido por ID |
| Pedido | `DELETE` | `/pedidos/{id}` | Remove um pedido por ID |

## Como Executar Localmente

1. Crie o banco de dados no MySQL:
   ```sql
   CREATE DATABASE baozi_store;
   ```
2. Configure usuário e senha do seu MySQL em `src/main/resources/application.properties`.
3. Execute a classe `ApiBaoziStoreApplication` pela IDE (ou via `./mvnw spring-boot:run`).
4. A API estará disponível em `http://localhost:8080`.
