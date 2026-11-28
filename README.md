# Baozi Store API

API REST da Baozi Store (loja de pão chinês) feita para a Atividade Prática de Desenvolvimento Web Back-End (UNINTER).
Controla clientes, produtos e pedidos simples (um cliente compra um único produto em determinada quantidade).

**Aluno:** Kevin Rosa, RU 5249515

## Tecnologias

- Java 17
- Spring Boot 3.3.5 (Web, padrão MVC)
- Spring Data JPA (Hibernate)
- Banco relacional H2 em arquivo (`./data/baozistore`)
- JSON nos endpoints
- Maven

## Estrutura

```
src/main/java/com/baozistore
├── BaoziStoreApplication.java
├── model        Cliente, Produto, Pedido (entidades JPA)
├── repository   ClienteRepository, ProdutoRepository, PedidoRepository (JpaRepository)
└── controller   ClienteController, ProdutoController, PedidoController (REST)
```

## Entidades

| Entidade | Campos |
|---|---|
| Cliente | id (Long), nome (String), clienteDesde (LocalDate) |
| Produto | id (Long), nome (String), preco (BigDecimal), estoque (Boolean) |
| Pedido | id (Long), clienteId (Long, FK cliente_id), produtoId (Long, FK produto_id), quantidade (Integer) |

## Endpoints

| Método | Endpoint | Descrição |
|---|---|---|
| POST | /clientes | Criar cliente |
| GET | /clientes | Listar clientes |
| GET | /clientes/{id} | Consultar cliente por ID |
| DELETE | /clientes/{id} | Apagar cliente |
| POST | /produtos | Criar produto |
| GET | /produtos | Listar produtos |
| GET | /produtos/{id} | Consultar produto por ID |
| DELETE | /produtos/{id} | Apagar produto |
| POST | /pedidos | Criar pedido |
| GET | /pedidos | Listar pedidos |
| GET | /pedidos/{id} | Consultar pedido por ID |
| DELETE | /pedidos/{id} | Apagar pedido |

Exemplos de corpo:

```json
POST /clientes  {"nome": "Kevin5249515", "clienteDesde": "2026-11-28"}
POST /produtos  {"nome": "Baozi de Porco", "preco": 8.50, "estoque": true}
POST /pedidos   {"clienteId": 1, "produtoId": 1, "quantidade": 12}
```

## Como executar

```
mvn spring-boot:run
```

A API sobe em `http://localhost:8080`. Console do banco: `http://localhost:8080/h2-console`
(JDBC URL `jdbc:h2:file:./data/baozistore`, usuário `sa`, senha vazia).

A resposta do pedido traz `clienteId` e `produtoId` e também os dados completos do cliente e do produto.
Campos obrigatórios faltando devolvem `400 Bad Request` com a mensagem do motivo.

Teste automatizado do CRUD: `mvn test`.

## Postman e documentação

- `BaoziStore.postman_collection.json`: coleção com todas as requisições usadas nos testes
- `prints/`: capturas do Postman
- `docs/caso_de_uso.png`: Diagrama de Caso de Uso UML
