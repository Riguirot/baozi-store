# Fase 3 — Planejamento da Solução
## API REST Baozi Store

**Disciplina:** Desenvolvimento Web Back-End — UNINTER  
**Base acadêmica:** *Trabalho de Desenvolvimento Web Back End — API REST Baozi Store*, Profa. Luciane Kanashiro, Me.  
**Status:** Concluída em 13/12/2026 — decisões técnicas e contratos principais aprovados.  
**Próxima fase:** Fase 4 — Modelagem e diagramas.

---

## 1. Objetivo da fase

Transformar os requisitos aprovados na Fase 2 em um plano técnico implementável, definindo tecnologias, organização do código, persistência, contratos HTTP/JSON, responsabilidades dos componentes e sequência de construção.

A Fase 3 não implementa a API. A implementação permanece reservada à Fase 5, depois da modelagem e dos diagramas.

### Referências no manual

- **PDF, p. 1:** objetivo, tecnologias citadas e estudo de caso.
- **PDF, p. 2–3:** DER, entidades, atributos e endpoints.
- **PDF, p. 5:** requisitos técnicos obrigatórios e arquitetura mínima.

O manual exige Java, Spring Boot, Spring Data JPA, banco relacional (MySQL, MariaDB ou H2), JSON e padrão MVC do Spring. Também determina os pacotes mínimos `model`, `repository` e `controller`.

---

## 2. Premissas e diretriz de escopo aprovadas

As seguintes decisões vêm das Fases 1 e 2 e permanecem válidas:

1. Entidades principais: `Cliente`, `Produto` e `Pedido`.
2. Cada pedido referencia um cliente, um produto e uma quantidade.
3. `Produto.estoque` é Boolean e indica disponibilidade para venda; não representa quantidade física.
4. Produto pode ser cadastrado indisponível.
5. No POST de Produto, se `estoque` for omitido, o valor persistido será `false`; somente `true` explícito o torna disponível.
6. `PUT /produtos/{id}` será implementado para atualizar os dados do produto, inclusive `estoque`.
7. Não haverá controle quantitativo, entradas, saídas, baixa automática ou histórico de estoque.
8. Pedido não pode ser criado para produto indisponível.
9. Quantidade do pedido deve ser inteiro positivo.
10. `clienteDesde` será gerado automaticamente.
11. Não permitir excluir cliente ou produto com pedidos associados; resposta HTTP 409.
12. O banco inicia sem dados de negócio; sem Seed, Flyway, Liquibase ou migrações versionadas.
13. Convenção HTTP: 200, 201, 204, 400, 404 e 409 conforme a especificação da Fase 2.

### 2.1. Diretriz de dimensionamento

O objetivo é cumprir com qualidade o que a atividade solicita, sem transformar o trabalho em um ERP ou em uma plataforma comercial. A solução será pequena, clara, testável e fácil de executar.

Não serão adicionados autenticação, pagamentos, faturamento, interface gráfica, controle quantitativo ou movimentação de estoque, relatórios gerenciais, múltiplos perfis de usuário, mensageria, microsserviços ou infraestrutura de nuvem. A qualidade será buscada com organização do código, validações, integridade referencial, respostas HTTP coerentes, testes Postman reproduzíveis e documentação de execução — não pela quantidade de tecnologias ou camadas.

### 2.2. Classificação das decisões

- **[M] Manual:** exigência expressa no PDF da professora.
- **[D] Derivada:** consequência necessária para realizar corretamente uma funcionalidade do manual.
- **[P] Projeto:** decisão complementar aprovada, sem atribuí-la indevidamente à professora.

A inclusão de `Pedido.valorTotal`, por exemplo, é uma decisão [P], não um atributo exigido expressamente pelo manual.

---

## 3. Stack tecnológica aprovada

| Item | Decisão aprovada | Observação |
|---|---|---|
| Linguagem | Java 21 LTS | Compatível com Spring Boot 4.2.0. |
| Framework | Spring Boot 4.2.0 | Versão estável disponível na data da aprovação. |
| Build | Maven | Utilizar Maven Wrapper para facilitar a execução em outro ambiente. |
| Banco | H2 em memória | Uma das opções relacionais expressamente aceitas pelo manual. |
| Persistência | Spring Data JPA | Utilizar Hibernate como implementação JPA fornecida pela configuração Spring Boot. |
| API REST | Spring MVC | Controllers REST com JSON. |
| Validação | Jakarta Bean Validation | Validar os campos de entrada nos DTOs. |
| Testes | Postman como meio principal e obrigatório de evidência | Não criar uma suíte automatizada extensa. |

### 3.1. Dependências previstas

A configuração inicial terá apenas as dependências necessárias ao escopo:

| Dependência | Finalidade |
|---|---|
| `spring-boot-starter-webmvc` | Endpoints REST com Spring MVC e servidor web embutido. |
| `spring-boot-starter-data-jpa` | JPA, Hibernate e Spring Data JPA. |
| `spring-boot-starter-validation` | Validação dos DTOs. |
| `com.h2database:h2` | Banco relacional em memória, com escopo de execução (`runtime`). |

Não serão adicionados Spring Security, Lombok, MapStruct, Flyway, Liquibase, Swagger ou bibliotecas adicionais sem necessidade demonstrada. Na linha Spring Boot 4, `spring-boot-starter-webmvc` é o starter específico de Spring MVC; a documentação atual marca `spring-boot-starter-web` como depreciado em favor dele.

---

## 4. Arquitetura e organização do código

### 4.1. Arquitetura mínima

O projeto seguirá a separação MVC solicitada pelo manual:

- **Model:** representação das entidades persistidas.
- **Repository:** interfaces de acesso e persistência com Spring Data JPA.
- **Controller:** exposição dos endpoints REST e recebimento das requisições HTTP.

### 4.2. Estrutura aprovada

```text
src/main/java/<pacote-base>/
├── model/
│   ├── Cliente.java
│   ├── Produto.java
│   └── Pedido.java
├── repository/
│   ├── ClienteRepository.java
│   ├── ProdutoRepository.java
│   └── PedidoRepository.java
├── controller/
│   ├── ClienteController.java
│   ├── ProdutoController.java
│   └── PedidoController.java
├── service/
│   ├── ClienteService.java
│   ├── ProdutoService.java
│   └── PedidoService.java
├── dto/
└── exception/
```

Os pacotes `model`, `repository` e `controller` são obrigatórios segundo o manual (p. 5). `service`, `dto` e `exception` são complementares e foram aprovados por manterem responsabilidades claras sem adicionar camadas excessivas.

### 4.3. Responsabilidades

| Componente | Responsabilidade |
|---|---|
| Controller | Receber requisições, acionar a camada Service e definir status HTTP. |
| Service | Aplicar regras de negócio e coordenar operações que envolvem mais de um repositório. |
| Repository | Consultar, salvar e excluir entidades via Spring Data JPA. |
| Model | Representar entidades e atributos persistidos. |
| DTO | Definir os dados aceitos e retornados pela API, sem expor associações JPA diretamente. |
| Exception | Centralizar o tratamento e a conversão de erros para respostas HTTP. |

A camada Service será usada principalmente para as regras que dependem de mais de uma entidade ou repositório, como criação de pedido, validação de disponibilidade e bloqueio de exclusões. DTOs serão simples e limitados aos contratos necessários. Não haverá módulos, microsserviços, abstrações genéricas ou camadas extras sem necessidade.

---

## 5. Modelagem de persistência e relacionamentos JPA

### 5.1. Entidades e atributos aprovados

| Entidade | Atributo | Tipo Java | Observação |
|---|---|---|---|
| Cliente | `id` | `Long` | Gerado automaticamente. |
| Cliente | `nome` | `String` | Obrigatório e não pode conter somente espaços. |
| Cliente | `clienteDesde` | `LocalDate` | Gerado pelo servidor no cadastro. |
| Produto | `id` | `Long` | Gerado automaticamente. |
| Produto | `nome` | `String` | Obrigatório e não pode conter somente espaços. |
| Produto | `preco` | `BigDecimal` | Obrigatório, maior que zero e representado com duas casas decimais. |
| Produto | `estoque` | `Boolean` | Disponibilidade para venda; somente `true` explícito habilita venda no POST. |
| Pedido | `id` | `Long` | Gerado automaticamente. |
| Pedido | `cliente` | Associação JPA com `Cliente` | Persistida pela chave estrangeira `cliente_id`. |
| Pedido | `produto` | Associação JPA com `Produto` | Persistida pela chave estrangeira `produto_id`. |
| Pedido | `quantidade` | `Integer` | Inteiro positivo. |
| Pedido | `valorTotal` | `BigDecimal` | Complemento [P], calculado e persistido ao criar o pedido. |

O manual apresenta `clienteId` e `produtoId` como identificadores `Long` e define os dados básicos do Pedido (p. 2–3). No código, a decisão aprovada é representar os vínculos como associações JPA; os DTOs e a representação JSON continuarão usando os identificadores `clienteId` e `produtoId`.

### 5.2. Cardinalidades e mapeamento JPA

- Um Cliente pode estar associado a vários Pedidos.
- Um Produto pode aparecer em vários Pedidos.
- Cada Pedido está associado a exatamente um Cliente.
- Cada Pedido está associado a exatamente um Produto.

`Pedido` terá dois relacionamentos `@ManyToOne`, com carregamento LAZY e chaves estrangeiras obrigatórias. Não serão criados relacionamentos inversos `@OneToMany` em Cliente e Produto, pois não são necessários para o escopo. Não será adotada exclusão em cascata.

### 5.3. Integridade referencial e exclusões

Antes de excluir Cliente ou Produto, a Service verificará se existem pedidos associados. Em caso afirmativo, a operação será recusada com HTTP 409. O pedido precisa ser excluído explicitamente antes do cliente ou produto.

### 5.4. Estratégia de carregamento e serialização

As associações `ManyToOne` usarão carregamento LAZY. Os Controllers retornarão DTOs, evitando serialização recursiva ou exposição direta das entidades JPA. A representação de Pedido exibirá `clienteId` e `produtoId`, não objetos completos aninhados.

### 5.5. Valor total do pedido — decisão aprovada (ADR-005)

O manual exige que o pedido identifique cliente, produto e quantidade, mas não exige expressamente um atributo de valor total. O projeto decidiu incluir `Pedido.valorTotal` como complemento pequeno e útil ao cenário de compra.

O valor será calculado exclusivamente pelo servidor no momento da criação:

```text
valorTotal = preço do produto no momento do pedido × quantidade
```

O total calculado será persistido em `Pedido` e não será recalculado quando o preço do produto mudar posteriormente. Assim, um pedido de cinco unidades a R$ 8,00 permanece com total de R$ 40,00, mesmo que o preço atual do produto passe a R$ 10,00.

O consumidor da API não enviará `valorTotal` no POST. A Service fará o cálculo usando `BigDecimal`; o DTO de resposta incluirá o total. Não serão adicionados pagamento, desconto, imposto, frete, carrinho ou outros mecanismos comerciais.

O registro formal está em [ADR-005 — Valor total do pedido como snapshot da criação](../ADRs/ADR-005_Valor_Total_do_Pedido.md).

---

## 6. Contrato REST e JSON

Os caminhos abaixo são convenções REST aprovadas para organizar os requisitos; o manual define as operações, mas não fixa literalmente os nomes das rotas.

| Recurso | Método | Caminho | Finalidade | Origem |
|---|---|---|---|---|
| Cliente | POST | `/clientes` | Cadastrar | [M] |
| Cliente | GET | `/clientes` | Listar | [M] |
| Cliente | GET | `/clientes/{id}` | Consultar por ID | [M] |
| Cliente | DELETE | `/clientes/{id}` | Excluir | [M] |
| Produto | POST | `/produtos` | Cadastrar | [M] |
| Produto | GET | `/produtos` | Listar | [M] |
| Produto | GET | `/produtos/{id}` | Consultar por ID | [M] |
| Produto | DELETE | `/produtos/{id}` | Excluir | [M] |
| Produto | PUT | `/produtos/{id}` | Atualizar dados e disponibilidade | [M] opcional + [P] |
| Pedido | POST | `/pedidos` | Registrar pedido | [M] |
| Pedido | GET | `/pedidos` | Listar | [M] |
| Pedido | GET | `/pedidos/{id}` | Consultar por ID | [M] |
| Pedido | DELETE | `/pedidos/{id}` | Excluir | [M] |

### 6.1. Regras gerais do contrato

- Requisições com corpo utilizarão JSON.
- Respostas de consulta retornarão JSON.
- Identificadores serão gerados pela persistência.
- O POST de Cliente não exigirá `clienteDesde`; o servidor preencherá a data.
- O POST de Produto aceitará `nome`, `preco` e, opcionalmente, `estoque`; ausência de `estoque` resulta em `false`.
- O POST de Pedido receberá `clienteId`, `produtoId` e `quantidade`; não aceitará `valorTotal` enviado pelo consumidor.
- A resposta de Pedido incluirá `id`, `clienteId`, `produtoId`, `quantidade` e `valorTotal` calculado.
- O PUT de Produto será integral para os campos editáveis: `nome`, `preco` e `estoque` devem ser enviados.
- Listagens retornarão arrays JSON, inclusive quando não houver registros.
- Não serão criados endpoints de movimentação de estoque, pagamento ou relatórios.

### 6.2. Exemplos de payloads

**POST /clientes — entrada**

```json
{
  "nome": "NomeDoAluno1234567"
}
```

**POST /clientes — resposta ilustrativa**

```json
{
  "id": 1,
  "nome": "NomeDoAluno1234567",
  "clienteDesde": "2026-12-13"
}
```

**POST /produtos — entrada sem disponibilidade informada**

```json
{
  "nome": "Baozi Tradicional",
  "preco": 8.00
}
```

Resultado: `estoque = false`.

**PUT /produtos/1 — entrada integral**

```json
{
  "nome": "Baozi Tradicional",
  "preco": 8.00,
  "estoque": true
}
```

**POST /pedidos — entrada**

```json
{
  "clienteId": 1,
  "produtoId": 1,
  "quantidade": 5
}
```

**POST /pedidos — resposta ilustrativa**

```json
{
  "id": 1,
  "clienteId": 1,
  "produtoId": 1,
  "quantidade": 5,
  "valorTotal": 40.00
}
```

O valor `40.00` é calculado no servidor a partir do preço unitário de R$ 8,00 vigente no momento da criação e da quantidade 5. O mesmo formato de resposta será utilizado nas consultas de Pedido e nas listagens.

---

## 7. Respostas HTTP, erros e logs

### 7.1. Convenção HTTP aprovada

| Código | Uso |
|---|---|
| 200 OK | GET e PUT com representação retornada. |
| 201 Created | POST concluído. |
| 204 No Content | DELETE concluído sem corpo de resposta. |
| 400 Bad Request | Corpo inválido ou regra de validação de formato/valor violada. |
| 404 Not Found | Recurso ou referência inexistente. |
| 409 Conflict | Operação incompatível com o estado atual, como produto indisponível ou exclusão bloqueada. |
| 500 Internal Server Error | Falha inesperada não tratada como erro de entrada ou regra de negócio. |

### 7.2. Formato padronizado de erro

O tratamento será centralizado com `@RestControllerAdvice`. O corpo de erro seguirá um formato simples:

```json
{
  "timestamp": "2026-12-13T22:30:00-03:00",
  "status": 400,
  "error": "Bad Request",
  "message": "A quantidade deve ser maior que zero.",
  "path": "/pedidos"
}
```

Quando vários campos forem inválidos, poderá ser incluída uma propriedade `details` com os campos e respectivas mensagens. O exemplo e o formato são decisões de projeto, não exigências textuais do manual.

### 7.3. Registro técnico de falhas

O JSON de erro permite ao consumidor identificar horário, status, mensagem e endpoint, mas não substitui o diagnóstico técnico interno. Para falhas inesperadas, a aplicação registrará a exceção e sua stack trace no log do servidor usando a infraestrutura padrão de logging do Spring Boot (SLF4J/Logback), sem expor stack trace ao Postman ou ao consumidor da API.

Não será necessário espalhar chamadas de log em todos os métodos. O registro detalhado ficará concentrado no tratamento de falhas inesperadas; erros esperados de validação e regras de negócio retornarão mensagens claras e não serão tratados como falhas internas.

---

## 8. Validações e regras por componente

| Regra | Local principal |
|---|---|
| Nome obrigatório e não vazio | DTO / Jakarta Bean Validation |
| Preço obrigatório e maior que zero | DTO / Jakarta Bean Validation |
| `estoque` omitido assume `false` no POST | DTO ou lógica de criação de Produto |
| Tipo incompatível para `estoque` | Conversão JSON / tratamento HTTP 400 |
| Quantidade inteira positiva | DTO / Jakarta Bean Validation |
| Cliente referenciado existe | PedidoService |
| Produto referenciado existe | PedidoService |
| Produto precisa estar disponível | PedidoService |
| Calcular e persistir `valorTotal` | PedidoService |
| `clienteDesde` automática | ClienteService ou criação da entidade |
| Bloquear exclusão de Cliente com pedidos | ClienteService |
| Bloquear exclusão de Produto com pedidos | ProdutoService |
| PUT exige os campos editáveis de Produto | DTO de atualização / validação de entrada |

As validações de formato serão aplicadas com Jakarta Bean Validation (`@NotBlank`, `@NotNull`, `@Positive`, `@DecimalMin` e equivalentes). As regras que dependem do estado do banco ficarão na camada Service.

Para `estoque`, o POST seguirá a regra já aprovada: campo omitido ou `false` resulta em `false`; somente `true` explícito resulta em `true`. Campo `null` será tratado como ausência e resultará em `false`; valor de tipo incompatível resulta em HTTP 400. No PUT, `nome`, `preco` e `estoque` são obrigatórios.

---

## 9. Configuração de inicialização e persistência H2

A decisão de banco e modo de execução está aprovada. A configuração prevista é:

- Banco: H2 em memória.
- Nome lógico: `baozistore`.
- URL JDBC: `jdbc:h2:mem:baozistore;DB_CLOSE_ON_EXIT=FALSE`.
- Estratégia de criação de tabelas: `spring.jpa.hibernate.ddl-auto=create-drop`.
- Aplicação inicia sem dados de negócio pré-carregados.
- Console web do H2 não será habilitado por padrão.
- Sem Seed, `import.sql`, `data.sql`, Flyway, Liquibase ou scripts de migração versionada.
- Os registros do cenário serão cadastrados manualmente via Postman.

Os dados permanecem disponíveis enquanto a aplicação está em execução e são descartados quando ela é encerrada. O Hibernate cria e remove a estrutura conforme o ciclo de vida da aplicação. Essa configuração é adequada ao escopo acadêmico e simplifica a reprodução da demonstração.

---

## 10. Estratégia de testes — escopo enxuto

- O Postman será o principal instrumento de teste funcional e de produção das evidências obrigatórias do manual.
- Serão testados POST, GET geral, GET por ID e DELETE para as três entidades, além do PUT de Produto aprovado pelo projeto.
- Serão executados cenários complementares para validações, referências inexistentes, produto indisponível, conflitos de exclusão e cálculo do total do pedido.
- Não será criada uma suíte automatizada extensa. Testes JUnit pontuais poderão ser adicionados somente se forem úteis e não aumentarem desnecessariamente a complexidade.

### Cenário específico para ADR-005

1. Cadastrar produto com preço de R$ 8,00 e disponibilidade `true`.
2. Criar pedido com quantidade 5.
3. Confirmar resposta com `valorTotal = 40.00`.
4. Alterar posteriormente o preço do produto para R$ 10,00 pelo PUT.
5. Consultar novamente o pedido e confirmar que `valorTotal` permanece em R$ 40,00.

Esse teste verifica que o pedido preserva o total calculado no momento da compra.

---

## 11. Sequência incremental de implementação

1. Criar o projeto Spring Boot com Java 21 e Maven Wrapper.
2. Configurar dependências, H2 e JPA; verificar inicialização.
3. Implementar Cliente (model, repository, service, DTOs e controller) e testar.
4. Implementar Produto, incluindo padrão `estoque = false` e PUT; testar.
5. Implementar Pedido com associações JPA e `valorTotal`; testar cálculo e persistência.
6. Implementar validações de referências e disponibilidade.
7. Implementar bloqueios de exclusão.
8. Padronizar respostas de erro e logs de falhas inesperadas.
9. Revisar todos os endpoints, atualizar README e preparar o repositório.

Os testes formais e capturas obrigatórias do Postman serão organizados na Fase 6, embora verificações locais ocorram durante a implementação.

---

## 12. Registro de decisões arquiteturais (ADRs)

Os ADRs serão simplificados e usados somente para decisões que afetem arquitetura, persistência ou interpretação relevante do modelo. Não será criado ADR para cada validação simples.

| ADR | Tema | Decisão | Status |
|---|---|---|---|
| ADR-001 | Banco e persistência | H2 em memória, sem seed ou migrações versionadas. | Aprovado |
| ADR-002 | Mapeamento JPA de Pedido | Dois `@ManyToOne` para Cliente e Produto, LAZY, sem relacionamentos inversos desnecessários ou cascata de exclusão. | Aprovado |
| ADR-003 | DTOs e Service | Utilizar ambos de forma enxuta para separar contrato, regras de negócio e persistência. | Aprovado |
| ADR-004 | Tratamento de erros | `@RestControllerAdvice`, JSON padronizado e log interno de stack trace para falhas inesperadas. | Aprovado |
| ADR-005 | Valor total do pedido | Calcular e persistir `valorTotal` na criação, com base no preço vigente e quantidade; não recalcular em mudanças futuras de preço. | Aprovado; registro individual criado |

---

## 13. Critérios de conclusão da Fase 3

Todos os pontos de planejamento foram aprovados em 13/12/2026:

- [x] Java e Spring Boot definidos: Java 21 + Spring Boot 4.2.0.
- [x] Ferramenta de build definida: Maven com Wrapper.
- [x] Dependências essenciais definidas.
- [x] Banco definido: H2 em memória.
- [x] Estrutura de pacotes e responsabilidades definida.
- [x] Relacionamentos JPA e cardinalidades definidos.
- [x] Atributos das entidades e extensão `Pedido.valorTotal` definidos.
- [x] Rotas e métodos HTTP definidos.
- [x] Contratos JSON de entrada e saída definidos.
- [x] PUT integral de Produto definido.
- [x] Validações e regras por componente definidas.
- [x] Tratamento de erros e registro interno de falhas definidos.
- [x] Estratégia de inicialização do H2 definida.
- [x] Estratégia de testes enxuta aprovada, com Postman como instrumento principal.
- [x] Sequência de implementação aprovada.
- [x] ADRs necessários registrados: ADR-001 a ADR-004 resumidos na seção 12 e ADR-005 em documento individual.

**Conclusão:** a Fase 3 está concluída. A próxima atividade é a Fase 4 — Modelagem e diagramas. A implementação não deve começar antes da conclusão da modelagem prevista no plano.

---

## 14. Rastreabilidade com o manual da professora

| Elemento | Origem / referência |
|---|---|
| Java, Spring Boot, Spring Data JPA | [M] PDF, p. 5 — Requisitos Técnicos Obrigatórios |
| Banco relacional (MySQL, MariaDB ou H2) | [M] PDF, p. 5 — Requisitos Técnicos Obrigatórios |
| JSON nos endpoints | [M] PDF, p. 5 — Requisitos Técnicos Obrigatórios |
| Padrão MVC | [M] PDF, p. 1 e p. 5 |
| Pacotes `model`, `repository`, `controller` | [M] PDF, p. 5 — Arquitetura mínima |
| Entidades, atributos e DER básico | [M] PDF, p. 2–3 |
| Pedido com cliente, produto e quantidade | [M] PDF, p. 2–3 |
| POST, GET por ID, GET geral e DELETE; PUT opcional | [M] PDF, p. 3 |
| Testes Postman | [M] PDF, p. 3–4 |
| `Pedido.valorTotal` | [P] Complemento aprovado pelo projeto; não é atributo exigido expressamente pelo manual |
| Formato JSON de erro, logs e convenções HTTP | [P] Decisões de projeto para consistência e diagnóstico |

---

## 15. Fontes

1. KANASHIRO, Luciane. *Trabalho de Desenvolvimento Web Back End — API REST Baozi Store*. Material da atividade prática da disciplina Desenvolvimento Web Back-End, UNINTER. Arquivo fornecido: `TRABALHO DE DESENVOLVIMENTO WEB BACK_2026.pdf`.
2. *Plano_de_Trabalho_Baozi_Store.md* — documento central do projeto.
3. *Fase_2_Engenharia_de_Requisitos_Baozi_Store.md* — especificação aprovada de requisitos.
4. Spring Boot. *Spring Boot 4.2.0 available now*, publicado em 19/11/2026: https://spring.io/blog/2026/11/19/spring-boot-4-2-0-available-now/.
5. Spring Boot. *System Requirements*: https://docs.spring.io/spring-boot/system-requirements.html.
6. Spring Boot. *Build Systems*: https://docs.spring.io/spring-boot/reference/using/build-systems.html.
7. Spring Boot. *SQL Databases*: https://docs.spring.io/spring-boot/reference/data/sql.html.
