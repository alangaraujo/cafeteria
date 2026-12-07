# harness-mcp (Go — CLI + MCP Server)

Projeto em **Go** voltado ao roadmap da vaga `DSHARNESS-125` (*Backend Sênior - Go | Inteligência Artificial*), construído para inspecionar, validar e acelerar o desenvolvimento do `cafeteria-app`.

## Evolução planejada (4 semanas)
1. **Semana 1 — CLI em Go:** inspecionar eventos/contratos em `../cafeteria-app`, validar aderência à `../specs/001-cafeteria-event-flow.md` e executar `mvn test`.
2. **Semana 2 — MCP Server em Go:** expor essas operações como *MCP Tools* (`list_events`, `validate_spec`, `run_tests`).
3. **Semana 3 — AST / Contexto + Agent Skills:** extrair assinaturas/campos dos `record` de eventos e validar automaticamente novas features geradas via *Spec-Driven Development*.
4. **Semana 4 — Segurança, Evals e Observabilidade:** logs estruturados (`log/slog`), métricas de uso/latência e suíte de *evals*.

## Pré-requisito
Instalar Go 1.22+ (`go version`) antes de iniciar a Semana 1:
```bash
# Exemplo via snap ou tarball oficial em https://go.dev/dl/
go mod init github.com/alanaraujo/cafeteria-harness
```
