# Roteiro de Testes — API Baozi Store

Fluxo: **cadastrar cliente → cadastrar produto → registrar pedido → consultar → aplicar regras → excluir**. A API não possui login.

## Antes de começar

1. Inicie a aplicação do zero, para os IDs começarem em 1 (veja o [README](../README.md)). Se ela já estiver rodando, reinicie.
2. No Postman, use `http://localhost:8080`. Nas requisições com corpo, escolha **Body → raw → JSON**.
3. Troque `NomeDoAluno1234567` pelo seu nome seguido do RU.
4. Execute os passos na ordem, sem reiniciar a aplicação.

Os passos 1 a 9, 20, 22 e 23 são os prints obrigatórios do PDF. Em cada print, mostre método, URL, corpo enviado, status e resposta.

## Parte 1 — Fluxo principal

O caminho normal do negócio. Gera os prints de POST e GET do PDF.

### 1. Cadastrar o cliente

`POST /clientes`

```json
{
  "nome": "NomeDoAluno1234567"
}
```

**Esperado:** 201. Recebe `id` 1; `clienteDesde` é a data de hoje, preenchida pelo servidor.

```json
{ "id": 1, "nome": "NomeDoAluno1234567", "clienteDesde": "2026-12-14" }
```

### 2. Cadastrar o produto

`POST /produtos`

```json
{
  "nome": "Baozi Tradicional",
  "preco": 8.00,
  "estoque": true
}
```

**Esperado:** 201. Recebe `id` 1 e fica disponível para venda.

```json
{ "id": 1, "nome": "Baozi Tradicional", "preco": 8.00, "estoque": true }
```

### 3. Registrar o pedido

`POST /pedidos`

```json
{
  "clienteId": 1,
  "produtoId": 1,
  "quantidade": 5
}
```

**Esperado:** 201. `valorTotal` = 40.00 (5 × 8.00), calculado pelo servidor.

```json
{ "id": 1, "clienteId": 1, "produtoId": 1, "quantidade": 5, "valorTotal": 40.00 }
```

### 4. Listar clientes

`GET /clientes`

**Esperado:** 200. A lista contém o cliente cadastrado.

```json
[{ "id": 1, "nome": "NomeDoAluno1234567", "clienteDesde": "2026-12-14" }]
```

### 5. Listar produtos

`GET /produtos`

**Esperado:** 200. A lista contém o Baozi Tradicional.

```json
[{ "id": 1, "nome": "Baozi Tradicional", "preco": 8.00, "estoque": true }]
```

### 6. Listar pedidos

`GET /pedidos`

**Esperado:** 200. A lista contém o pedido.

```json
[
  {
    "id": 1,
    "clienteId": 1,
    "produtoId": 1,
    "quantidade": 5,
    "valorTotal": 40.00
  }
]
```

### 7. Consultar o cliente por ID

`GET /clientes/1`

**Esperado:** 200. Mesmos dados do cadastro.

```json
{ "id": 1, "nome": "NomeDoAluno1234567", "clienteDesde": "2026-12-14" }
```

### 8. Consultar o produto por ID

`GET /produtos/1`

**Esperado:** 200. Mesmos dados do cadastro.

```json
{ "id": 1, "nome": "Baozi Tradicional", "preco": 8.00, "estoque": true }
```

### 9. Consultar o pedido por ID

`GET /pedidos/1`

**Esperado:** 200. `clienteId` 1, `produtoId` 1, quantidade 5 e total 40.00.

```json
{ "id": 1, "clienteId": 1, "produtoId": 1, "quantidade": 5, "valorTotal": 40.00 }
```

## Parte 2 — Regras de negócio

Comprovam as regras do projeto. Os prints são opcionais.

### 10. Alterar o preço do produto

`PUT /produtos/1`

```json
{
  "nome": "Baozi Tradicional",
  "preco": 10.00,
  "estoque": true
}
```

**Esperado:** 200. O preço passa a 10.00.

```json
{ "id": 1, "nome": "Baozi Tradicional", "preco": 10.00, "estoque": true }
```

### 11. Conferir que o pedido antigo não mudou

`GET /pedidos/1`

**Esperado:** 200. `valorTotal` continua 40.00.

```json
{ "id": 1, "clienteId": 1, "produtoId": 1, "quantidade": 5, "valorTotal": 40.00 }
```

### 12. Cadastrar produto sem informar `estoque`

`POST /produtos`

```json
{
  "nome": "Baozi Doce",
  "preco": 9.00
}
```

**Esperado:** 201. Recebe `id` 2 e `estoque` = false.

```json
{ "id": 2, "nome": "Baozi Doce", "preco": 9.00, "estoque": false }
```

### 13. Pedir um produto indisponível

`POST /pedidos`

```json
{
  "clienteId": 1,
  "produtoId": 2,
  "quantidade": 1
}
```

**Esperado:** 409. O pedido não é criado.

```json
{
  "status": 409,
  "error": "Conflict",
  "message": "Produto com id 2 está indisponível para venda.",
  "path": "/pedidos"
}
```

### 14. Pedir com quantidade zero

`POST /pedidos`

```json
{
  "clienteId": 1,
  "produtoId": 1,
  "quantidade": 0
}
```

**Esperado:** 400. A resposta aponta o campo `quantidade`.

```json
{
  "status": 400,
  "error": "Bad Request",
  "message": "A quantidade deve ser maior que zero.",
  "path": "/pedidos",
  "details": [
    {
      "field": "quantidade",
      "message": "A quantidade deve ser maior que zero."
    }
  ]
}
```

### 15. Pedir com quantidade decimal

`POST /pedidos`

```json
{
  "clienteId": 1,
  "produtoId": 1,
  "quantidade": 2.5
}
```

**Esperado:** 400. Não há arredondamento para 2.

```json
{
  "status": 400,
  "error": "Bad Request",
  "message": "Corpo da requisição ausente, mal formado ou com tipo de dado inválido.",
  "path": "/pedidos"
}
```

### 16. Pedir com cliente inexistente

`POST /pedidos`

```json
{
  "clienteId": 99,
  "produtoId": 1,
  "quantidade": 5
}
```

**Esperado:** 404. A mensagem informa o cliente não encontrado.

```json
{
  "status": 404,
  "error": "Not Found",
  "message": "Cliente com id 99 não encontrado.",
  "path": "/pedidos"
}
```

### 17. Cadastrar cliente sem nome

`POST /clientes`

```json
{
  "nome": ""
}
```

**Esperado:** 400. A resposta aponta o campo `nome`.

```json
{
  "status": 400,
  "error": "Bad Request",
  "message": "O nome é obrigatório.",
  "path": "/clientes",
  "details": [{ "field": "nome", "message": "O nome é obrigatório." }]
}
```

### 18. Excluir cliente que tem pedido

`DELETE /clientes/1`

**Esperado:** 409. O cliente continua cadastrado.

```json
{
  "status": 409,
  "error": "Conflict",
  "message": "Cliente com id 1 possui pedidos associados e não pode ser excluído.",
  "path": "/clientes/1"
}
```

### 19. Excluir produto que tem pedido

`DELETE /produtos/1`

**Esperado:** 409. O produto continua cadastrado.

```json
{
  "status": 409,
  "error": "Conflict",
  "message": "Produto com id 1 possui pedidos associados e não pode ser excluído.",
  "path": "/produtos/1"
}
```

## Parte 3 — Exclusões

A ordem importa: o pedido sai primeiro.

### 20. Excluir o pedido 📷

`DELETE /pedidos/1`

**Esperado:** 204. Resposta sem corpo.

### 21. Confirmar a exclusão

`GET /pedidos/1`

**Esperado:** 404. O pedido não existe mais.

```json
{
  "status": 404,
  "error": "Not Found",
  "message": "Pedido com id 1 não encontrado.",
  "path": "/pedidos/1"
}
```

### 22. Excluir o produto 📷

`DELETE /produtos/1`

**Esperado:** 204. Agora é permitido, pois não há pedidos.

### 23. Excluir o cliente 📷

`DELETE /clientes/1`

**Esperado:** 204. Agora é permitido, pois não há pedidos.

## Encerramento

Pare a aplicação, inicie novamente e execute `GET /clientes`. O esperado é `200` com `[]`, pois o banco H2 fica em memória.

Nas respostas de erro, o campo `timestamp` também aparece; ele foi omitido aqui porque muda a cada execução.
