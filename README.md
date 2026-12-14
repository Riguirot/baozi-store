# Baozi Store — API REST

API REST para o controle básico de **clientes, produtos e pedidos** da Baozi Store, uma pequena loja de pãozinho chinês.

Trabalho prático da disciplina Desenvolvimento Web Back-End — UNINTER.

## Tecnologias

- Java 21 e Spring Boot 4.2.0 (Spring MVC, Spring Data JPA e Bean Validation)
- Banco relacional H2 em memória
- Maven (com Maven Wrapper) e Postman

## Como executar

**Pré-requisito:** JDK 21. Não é preciso instalar o Maven nem um servidor de banco de dados. Na primeira execução, é necessário acesso à internet para baixar as dependências.

Obtenha o código e, na pasta do projeto, execute:

**Windows (PowerShell)**

```powershell
.\mvnw.cmd spring-boot:run
```

**Linux e macOS**

```bash
./mvnw spring-boot:run
```

A API fica disponível em `http://localhost:8080`. Não há página inicial: acessar a raiz retorna 404. Para encerrar, use `Ctrl+C`.

Se o terminal usar outra versão do Java, aponte `JAVA_HOME` para o JDK 21 antes de executar. Exemplo no PowerShell (ajuste o caminho):

```powershell
$env:JAVA_HOME = "C:\Program Files\Java\jdk-21"
```

> O banco inicia vazio e os dados são descartados quando a aplicação é encerrada.

## Endpoints

| Método | Caminho          | Operação          | Sucesso |
| ------ | ---------------- | ----------------- | ------- |
| POST   | `/clientes`      | Cadastrar cliente | 201     |
| GET    | `/clientes`      | Listar clientes   | 200     |
| GET    | `/clientes/{id}` | Consultar cliente | 200     |
| DELETE | `/clientes/{id}` | Excluir cliente   | 204     |
| POST   | `/produtos`      | Cadastrar produto | 201     |
| GET    | `/produtos`      | Listar produtos   | 200     |
| GET    | `/produtos/{id}` | Consultar produto | 200     |
| PUT    | `/produtos/{id}` | Atualizar produto | 200     |
| DELETE | `/produtos/{id}` | Excluir produto   | 204     |
| POST   | `/pedidos`       | Registrar pedido  | 201     |
| GET    | `/pedidos`       | Listar pedidos    | 200     |
| GET    | `/pedidos/{id}`  | Consultar pedido  | 200     |
| DELETE | `/pedidos/{id}`  | Excluir pedido    | 204     |

## Exemplos

Os corpos das requisições são enviados em JSON (`Content-Type: application/json`).

**Cadastrar cliente** — `POST /clientes`

Requisição:

```json
{ "nome": "NomeDoAluno1234567" }
```

Resposta (`201 Created`):

```json
{ "id": 1, "nome": "NomeDoAluno1234567", "clienteDesde": "2026-12-14" }
```

**Cadastrar produto** — `POST /produtos`

Requisição:

```json
{ "nome": "Baozi Tradicional", "preco": 8.00, "estoque": true }
```

Resposta (`201 Created`):

```json
{ "id": 1, "nome": "Baozi Tradicional", "preco": 8.00, "estoque": true }
```

**Registrar pedido** — `POST /pedidos`

Requisição:

```json
{ "clienteId": 1, "produtoId": 1, "quantidade": 5 }
```

Resposta (`201 Created`):

```json
{ "id": 1, "clienteId": 1, "produtoId": 1, "quantidade": 5, "valorTotal": 40.00 }
```

## Regras de negócio

- `clienteDesde` é preenchido automaticamente no cadastro.
- `estoque` indica se o produto está **disponível para venda** (não é quantidade). No cadastro, se não for informado, vale `false`.
- O preço deve ser maior que zero, com até duas casas decimais.
- A atualização de produto (`PUT`) exige `nome`, `preco` e `estoque`.
- A quantidade do pedido deve ser um inteiro maior que zero.
- Não é possível registrar pedido de produto indisponível.
- `valorTotal` é calculado pelo servidor na criação do pedido e não muda se o preço do produto for alterado depois.
- Cliente ou produto com pedidos não pode ser excluído: exclua os pedidos primeiro.

## Erros

| Código    | Situação                                                 |
| --------- | -------------------------------------------------------- |
| 400       | Dados ausentes, inválidos ou com tipo incorreto          |
| 404       | Recurso, referência ou rota inexistente                  |
| 405 / 415 | Método HTTP ou tipo de conteúdo não suportado            |
| 409       | Produto indisponível ou exclusão de registro com pedidos |
| 500       | Falha inesperada (detalhes apenas no log do servidor)    |

```json
{
  "timestamp": "2026-12-14T10:00:00-03:00",
  "status": 409,
  "error": "Conflict",
  "message": "Produto com id 1 está indisponível para venda.",
  "path": "/pedidos"
}
```

Erros de validação incluem também a lista `details`, com o campo e a mensagem.

## Estrutura

```text
src/main/java/com/baozistore/
├── controller/   endpoints REST
├── service/      regras de negócio
├── repository/   acesso ao banco (Spring Data JPA)
├── model/        entidades Cliente, Produto e Pedido
├── dto/          dados de entrada e saída da API
└── exception/    tratamento de erros
```

## Testes no Postman

Importe o arquivo [`postman/Baozi_Store.postman_collection.json`](postman/Baozi_Store.postman_collection.json). As requisições usam os IDs `1`, gerados em um banco recém-iniciado.

Cadastre primeiro o cliente e o produto, depois o pedido. Ao excluir, comece pelo pedido.

## Documentação

O planejamento, os diagramas e as decisões do projeto estão na pasta [`docs/`](docs/).
