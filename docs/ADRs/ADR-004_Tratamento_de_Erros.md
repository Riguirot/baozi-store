# ADR-004 — Tratamento centralizado de erros

**Projeto:** API REST Baozi Store  
**Status:** Aprovado  
**Data da decisão:** 13/12/2026  
**Fase:** 3 — Planejamento da Solução  
**Classificação:** Decisão do projeto [P].  
**Registro:** documento individual criado em 14/12/2026.

---

## 1. Contexto

A API precisa responder aos cenários de erro com códigos HTTP coerentes e mensagens claras, sem expor detalhes internos.

## 2. Decisão

Centralizar o tratamento em `@RestControllerAdvice`, com JSON contendo `timestamp`, `status`, `error`, `message` e `path`, além de `details` quando houver campos inválidos. Falhas inesperadas registram a stack trace apenas no log do servidor.

## 3. Alternativas consideradas

| Alternativa | Avaliação |
|---|---|
| Resposta padrão do Spring Boot | Não exige código, mas não permite controlar as mensagens e o formato. |
| `try/catch` em cada controller | Repete código e tende a gerar respostas diferentes. |
| `@RestControllerAdvice` | Um único ponto de tratamento. **Alternativa escolhida.** |

## 4. Consequências

### Positivas

- As respostas de erro seguem um formato único.
- A stack trace não chega ao consumidor da API.

### Limites e custos

- O formato de erro é uma decisão do projeto, não uma exigência do manual.

## 5. Rastreabilidade

- **Projeto:** DEC08 (códigos HTTP).
