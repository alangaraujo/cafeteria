# Cafeteria — Laboratório AI Coder & Smart Harness

Repositório de estudo prático estruturado para unir **Spec-Driven Development**, **Java Event-Driven** e engenharia de agentes em **Go (CLI + MCP Server + Evals)**.

## Estrutura

```text
cafeteria/
├── specs/          # Especificações formais (contratos de eventos e regras de negócio)
├── skills/         # Agent Skills reutilizáveis para evoluir o projeto
├── cafeteria-app/  # App Spring Boot (Java 17) com eventos em memória
└── harness-mcp/    # CLI + MCP Server em Go (Roadmap Semanas 1–4)
```

## Como executar o `cafeteria-app`

```bash
cd cafeteria-app
mvn test
mvn spring-boot:run
```

Criar um pedido via API:

```bash
curl -X POST http://localhost:8080/orders \
  -H "Content-Type: application/json" \
  -d '{"customerName":"Alan","item":"Espresso","amount":12.50}'
```

Consultar um pedido:

```bash
curl http://localhost:8080/orders/<ORDER_ID>
```
