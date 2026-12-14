# ADR-005 — Valor total do pedido como snapshot da criação

**Projeto:** API REST Baozi Store  
**Status:** Aprovado  
**Data da decisão:** 13/12/2026  
**Fase:** 3 — Planejamento da Solução  
**Classificação:** Decisão complementar do projeto [P]; não é atributo exigido expressamente pelo manual da professora.

---

## 1. Contexto

O manual da atividade define que um Pedido deve relacionar cliente, produto e quantidade. Também define `Produto.preco` como `BigDecimal`. O manual não exige expressamente um atributo `valorTotal` em Pedido.

Durante o planejamento do contrato JSON, foi discutido que apresentar o total da compra melhora a clareza do registro sem ampliar significativamente o escopo. Por exemplo, cinco unidades de um produto que custa R$ 8,00 correspondem a R$ 40,00.

Também é necessário preservar o valor histórico do pedido. Se o preço atual do produto mudar no futuro, o total de um pedido já realizado não deve mudar retroativamente.

## 2. Decisão

Adicionar o atributo abaixo à entidade `Pedido`:

```java
private BigDecimal valorTotal;
```

A `PedidoService` calculará o total no momento da criação, usando o preço vigente do produto e a quantidade solicitada:

```text
valorTotal = produto.preco × pedido.quantidade
```

O resultado será persistido no registro do pedido. Não será recalculado quando o preço do produto for alterado posteriormente.

O consumidor da API não enviará `valorTotal` no POST. O sistema será responsável pelo cálculo. O atributo será incluído nos DTOs de resposta de Pedido, tanto em consulta individual quanto em listagem.

## 3. Alternativas consideradas

| Alternativa | Avaliação |
|---|---|
| Não apresentar valor total | Segue estritamente os atributos sugeridos no manual, mas deixa de exibir uma informação diretamente derivável do preço e da quantidade. |
| Calcular o total em cada consulta, usando o preço atual do produto | Evita persistir o total, mas altera o valor histórico de pedidos quando o preço do produto muda. |
| Calcular e persistir `valorTotal` no momento da criação | Mantém o contrato simples e preserva o total registrado na compra. **Alternativa escolhida.** |

## 4. Consequências

### Positivas

- O consumidor recebe o valor total sem realizar cálculo próprio.
- O cálculo é feito no servidor, evitando que o cliente da API envie um total inconsistente.
- O pedido preserva seu total original mesmo quando o preço atual do produto muda.
- A alteração exige apenas um atributo adicional e uma operação de cálculo na camada Service.

### Limites e custos

- A entidade Pedido passa a ter um atributo complementar que não aparece na lista sugerida pela professora.
- O valor deve ser calculado antes da persistência e não deve ser sobrescrito em consultas ou alterações posteriores de Produto.
- O escopo permanece restrito ao cálculo do total; não serão adicionados pagamentos, descontos, impostos, frete, carrinho ou histórico de preço completo.

## 5. Impacto no contrato JSON

### POST `/pedidos` — entrada

```json
{
  "clienteId": 1,
  "produtoId": 1,
  "quantidade": 5
}
```

`valorTotal` não é aceito como entrada.

### Resposta de criação e consultas de Pedido

```json
{
  "id": 1,
  "clienteId": 1,
  "produtoId": 1,
  "quantidade": 5,
  "valorTotal": 40.00
}
```

O exemplo considera preço unitário de R$ 8,00 no instante da criação.

## 6. Verificação

1. Cadastrar produto com preço R$ 8,00 e disponibilidade `true`.
2. Criar pedido de cinco unidades.
3. Verificar `valorTotal = 40.00` na resposta e em consultas posteriores.
4. Alterar o preço do produto para R$ 10,00 pelo PUT.
5. Consultar novamente o pedido e verificar que o total permanece R$ 40,00.

## 7. Rastreabilidade

- **Manual:** `TRABALHO DE DESENVOLVIMENTO WEB BACK_2026.pdf`, p. 2–3 — Pedido contém cliente, produto e quantidade; Produto contém preço.
- **Projeto:** decisão aprovada durante a Fase 3 em 13/12/2026.
- **Documento de planejamento:** `Fase_3_Planejamento_da_Solucao_Baozi_Store.md`, seção 5.5.
