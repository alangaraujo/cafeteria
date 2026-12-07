# SPEC-001: Fluxo Event-Driven da Cafeteria

## 1. Objetivo
Definir o contrato de domínio, os eventos assíncronos em memória e as regras de transição de estado de uma cafeteria simples envolvendo **Cliente**, **Caixa (Cashier)** e **Barista**.

## 2. Atores e Responsabilidades
- **Cliente (`OrderController`):** cria um pedido via HTTP (`POST /orders`) e consulta o status (`GET /orders/{id}`).
- **Caixa (`CashierService`):** recebe o pedido, registra a criação (`OrderPlacedEvent`), valida e processa o pagamento (`OrderPaidEvent`).
- **Barista (`BaristaService`):** reage a `OrderPaidEvent`, inicia o preparo (`OrderPreparingEvent`), finaliza a bebida (`OrderReadyEvent`) e realiza a entrega ao cliente (`OrderDeliveredEvent`).

## 3. Contratos de Eventos (Imutáveis)
Todos os eventos devem ser `record` imutáveis no pacote `com.cafeteria.event` e conter `orderId` (`UUID`) e `occurredAt` (`Instant`).

| Evento | Publicador | Consumidor | Campos obrigatórios |
|---|---|---|---|
| `OrderPlacedEvent` | `CashierService` | `CashierService` (pagamento) | `orderId`, `customerName`, `item`, `amount`, `occurredAt` |
| `OrderPaidEvent` | `CashierService` | `BaristaService` | `orderId`, `item`, `amount`, `occurredAt` |
| `OrderPreparingEvent` | `BaristaService` | `OrderTracker` | `orderId`, `baristaName`, `occurredAt` |
| `OrderReadyEvent` | `BaristaService` | `OrderTracker` | `orderId`, `item`, `occurredAt` |
| `OrderDeliveredEvent` | `BaristaService` | `OrderTracker` | `orderId`, `customerName`, `occurredAt` |

## 4. Máquina de Estados do Pedido (`OrderStatus`)
```text
PLACED -> PAID -> PREPARING -> READY -> DELIVERED
```

## 5. Regras de Negócio e Invariantes
1. `customerName` e `item` não podem ser nulos ou em branco.
2. `amount` deve ser maior que zero (`amount > 0`).
3. Cada transição de estado deve ser registrada no histórico de eventos do pedido (`OrderHistory`), preservando a ordem cronológica.
4. O barramento de eventos usa `ApplicationEventPublisher` e `@EventListener` do Spring Boot (em memória).

## 6. Critérios de Aceite
- [ ] `POST /orders` com dados válidos retorna `201 Created` com `id`, `status` e histórico de eventos.
- [ ] `POST /orders` com `amount <= 0` ou campos obrigatórios vazios retorna `400 Bad Request`.
- [ ] Ao criar um pedido válido, todos os 5 eventos são disparados na ordem correta e o pedido termina com status `DELIVERED`.
- [ ] `GET /orders/{id}` retorna o estado atual e o histórico completo do pedido (ou `404 Not Found` se inexistente).
