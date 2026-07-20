# Gateway Payment Integration

API REST em Java 21 / Spring Boot que integra com o **Mercado Pago** para cadastro de pedidos, geração de cobranças e consulta de status de pagamento.

Repositório: https://github.com/juciejunior/gateway-payment-integration

## Equipe

Juciê Avelino, Pedro Henrique e Maria Alyce Barreto

## Endpoints

| Método | Endpoint | Descrição |
|---|---|---|
| POST | `/orders` | Cadastra um pedido e gera a cobrança no Mercado Pago |
| GET | `/orders` | Lista o histórico de pedidos |
| GET | `/orders/{id}` | Consulta o pedido e atualiza o status junto ao gateway |
| GET | `/swagger-ui.html` | Documentação interativa (OpenAPI) |

## Como rodar

```
docker-compose up -d postgres
export MERCADOPAGO_API_TOKEN=TEST-xxxxx   # access token de teste (sandbox)
./mvnw spring-boot:run
```

