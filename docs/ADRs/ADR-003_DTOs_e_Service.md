# ADR-003 — Uso enxuto de DTOs e camada Service

**Projeto:** API REST Baozi Store  
**Status:** Aprovado  
**Data da decisão:** 13/12/2026  
**Fase:** 3 — Planejamento da Solução  
**Classificação:** Decisão do projeto [P].  
**Registro:** documento individual criado em 14/12/2026.

---

## 1. Contexto

O manual exige, no mínimo, os pacotes `model`, `repository` e `controller`. O projeto tem regras de negócio que envolvem mais de uma entidade.

## 2. Decisão

Acrescentar os pacotes `service`, para as regras de negócio, e `dto`, para os dados de entrada e saída da API.

## 3. Alternativas consideradas

| Alternativa | Avaliação |
|---|---|
| Somente os três pacotes mínimos | Menos arquivos, mas as regras ficam nos controllers e as entidades são expostas diretamente. |
| `service` e `dto` enxutos | Separa contrato, regras e persistência. **Alternativa escolhida.** |

## 4. Consequências

### Positivas

- Os controllers ficam pequenos.
- O consumidor não define campos controlados pelo servidor, como `id` e `clienteDesde`.

### Limites e custos

- Há mais classes para manter.
- Exige converter entidades em DTOs.

## 5. Rastreabilidade

- **Manual:** p. 5 — arquitetura mínima.
