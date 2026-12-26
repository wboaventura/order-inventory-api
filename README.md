# Order & Inventory API

API REST de pedidos e estoque, feita com Java 21 e Spring Boot, com foco em consistência: o sistema não vende o que não tem, mesmo com pedidos simultâneos.

## Funcionalidades

- Cadastro, atualização, entrada de estoque e desativação de produtos
- Cadastro de clientes com e-mail e documento únicos
- Pedidos com baixa de estoque, pagamento, envio e cancelamento
- Listagens paginadas e erros padronizados com `ProblemDetail`

## Regras de negócio

- O pedido é criado em uma única transação: se faltar estoque em um item, nada é gravado.
- O item guarda o preço do momento da compra.
- Fluxo de status: `CREATED → PAID → SHIPPED`.
- O cancelamento é permitido antes do envio e devolve os itens ao estoque.
- Produtos desativados não podem ser vendidos, mas continuam no histórico.

## Decisões técnicas

- **Concorrência:** bloqueio otimista com `@Version` em produtos e pedidos. Quem perde a disputa recebe `409 Conflict`.
- **Domínio:** as regras de estoque e status ficam nas entidades.
- **Banco:** migrações versionadas com Flyway e `ddl-auto=validate`.
- **Qualidade:** testes de domínio, service, controller e concorrência, executados no GitHub Actions.

## Tecnologias

Java 21 · Spring Boot 4.2 · Spring Data JPA · PostgreSQL · Flyway · Swagger (springdoc) · Docker · JUnit 5 · Mockito

## Como rodar

Pré-requisitos: JDK 21 e Docker.

```bash
docker compose up -d
./mvnw spring-boot:run
```

- Swagger UI: http://localhost:8080/swagger-ui/index.html

## Rotas

| Método | Rota | Descrição |
|---|---|---|
| POST | `/api/v1/products` | Cadastra um produto |
| GET | `/api/v1/products` | Lista os produtos ativos |
| GET | `/api/v1/products/{id}` | Busca um produto |
| PUT | `/api/v1/products/{id}` | Atualiza nome e preço |
| PATCH | `/api/v1/products/{id}/stock` | Dá entrada no estoque |
| DELETE | `/api/v1/products/{id}` | Desativa o produto |
| POST | `/api/v1/customers` | Cadastra um cliente |
| GET | `/api/v1/customers` | Lista os clientes |
| GET | `/api/v1/customers/{id}` | Busca um cliente |
| POST | `/api/v1/orders` | Cria um pedido |
| GET | `/api/v1/orders` | Lista os pedidos |
| GET | `/api/v1/orders/{id}` | Busca um pedido |
| PATCH | `/api/v1/orders/{id}/pay` | Marca como pago |
| PATCH | `/api/v1/orders/{id}/ship` | Marca como enviado |
| PATCH | `/api/v1/orders/{id}/cancel` | Cancela e devolve o estoque |

A API não tem autenticação: o foco deste projeto é a regra de negócio. JWT está demonstrado no [payment-system](https://github.com/wboaventura/payment-system).

## Exemplos

Produto:

```json
{ "sku": "TEC-001", "name": "Teclado mecânico", "price": 250.00, "stockQuantity": 10 }
```

Cliente (CPF ou CNPJ só com números):

```json
{ "name": "Ana Silva", "email": "ana@exemplo.com", "document": "12345678909" }
```

Pedido:

```json
{ "customerId": 1, "items": [ { "productId": 1, "quantity": 2 } ] }
```

## Testes

Alguns testes usam o banco, então suba o Docker antes:

```bash
docker compose up -d
./mvnw test
```

## Autor

[Willian Boaventura](https://github.com/wboaventura)
