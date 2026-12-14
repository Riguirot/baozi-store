# ADR-002 — Associações JPA de Pedido com Cliente e Produto

**Projeto:** API REST Baozi Store  
**Status:** Aprovado  
**Data da decisão:** 13/12/2026  
**Fase:** 3 — Planejamento da Solução  
**Classificação:** Decisão do projeto [P].  
**Registro:** documento individual criado em 14/12/2026.

---

## 1. Contexto

O manual sugere os atributos `clienteId` e `produtoId` (`Long`) em Pedido e apresenta um DER em que Pedido se relaciona com Cliente e Produto.

## 2. Decisão

`Pedido` usa duas associações `@ManyToOne`, obrigatórias e com carregamento LAZY. Não há relacionamentos inversos (`@OneToMany`) nem exclusão em cascata. A API continua expondo `clienteId` e `produtoId` no JSON.

## 3. Alternativas consideradas

| Alternativa | Avaliação |
|---|---|
| Guardar apenas os IDs como `Long` | Segue literalmente os atributos sugeridos, mas o mapeamento não declara o relacionamento entre as entidades. |
| `@ManyToOne` sem relacionamentos inversos | Declara o relacionamento e gera as chaves estrangeiras, sem complexidade extra. **Alternativa escolhida.** |
| Relacionamentos bidirecionais | Acrescentam listas em Cliente e Produto que o escopo não usa. |

## 4. Consequências

### Positivas

- O banco garante a integridade pelas chaves estrangeiras.
- Não há risco de recursão na serialização, pois a API retorna DTOs.

### Limites e custos

- O código difere dos atributos sugeridos no manual; a diferença deve ser explicada no relatório.
- A exclusão de Cliente ou Produto com pedidos precisa ser verificada na Service para responder 409.

## 5. Rastreabilidade

- **Manual:** p. 2–3 — DER e atributos sugeridos.
- **Projeto:** DEC04.
