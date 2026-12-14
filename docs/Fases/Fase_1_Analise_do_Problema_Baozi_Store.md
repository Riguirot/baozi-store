# Fase 1 — Análise do Problema: Baozi Store

**Projeto:** API REST Baozi Store  
**Disciplina:** Desenvolvimento Web Back-End — UNINTER  
**Documento-base:** *Trabalho de Desenvolvimento Web Back End — API REST Baozi Store*, Profa. Luciane Kanashiro, Me.  
**Data do registro:** 13/12/2026  
**Status:** Fase 1 concluída em 13/12/2026 — ambiguidades centrais discutidas e decisões DEC01–DEC09 aprovadas. Os detalhes de requisitos e critérios de aceitação serão formalizados na Fase 2.

> **Como ler este documento**  
> **[Manual]** significa que a informação está expressamente descrita no PDF da professora.  
> **[Análise]** significa uma interpretação necessária para organizar o problema, sem ser uma exigência literal do manual.  
> **[Em aberto]** significa que o manual não esclarece o ponto; a decisão será tomada na especificação de requisitos ou no planejamento técnico.

---

## 1. Finalidade da análise

Esta fase busca compreender o problema de negócio apresentado no manual antes de definir requisitos detalhados, desenhar a solução ou escrever código.

A análise deve responder: qual necessidade será atendida, quem interage com a API, quais informações precisam ser controladas, como os dados se relacionam e quais limites devem ser respeitados.

**Fontes principais:**
- Manual da professora, p. 1: “Objetivo do Trabalho” e “Descrição do Estudo de Caso”.
- Manual da professora, p. 2: informações que cada pedido deve conter e DER simplificado.
- Manual da professora, p. 4: ator indicado para o Diagrama de Caso de Uso.

## 2. Contexto do negócio

### 2.1. Situação apresentada no manual

**[Manual]** A Baozi Store é uma pequena loja de um empresário local que está iniciando um negócio de venda de pãozinho chinês. A loja deseja informatizar o controle básico de clientes, produtos e pedidos. O cenário inicial considera que a loja trabalha com apenas um tipo de pão.

O manual determina que a API permita cadastrar clientes, cadastrar produtos e registrar pedidos simples. Cada pedido representa a compra de um único produto por um cliente, em determinada quantidade.

**Referência:** manual, p. 1, seção “Descrição do Estudo de Caso”.

### 2.2. O que sabemos e o que não sabemos sobre a situação atual

| Informação | Situação | Origem |
|---|---|---|
| Nome do negócio: Baozi Store | Definido | [Manual] |
| Atividade: venda de pãozinho chinês | Definida | [Manual] |
| Porte/contexto: pequeno negócio local | Definido | [Manual] |
| Produto inicial: um tipo de pão | Definido | [Manual] |
| Necessidade: informatizar o controle de clientes, produtos e pedidos | Definida | [Manual] |
| Como a loja controla essas informações atualmente | Não informado | [Em aberto] |
| Quantidade de funcionários ou perfis de acesso | Não informado | [Em aberto] |
| Volume diário/mensal de clientes e pedidos | Não informado | [Em aberto] |
| Processo de pagamento, entrega ou faturamento | Não informado | [Em aberto] |

**Cuidado de escopo:** não vamos inventar que a loja utiliza cadernos, planilhas ou outro processo atual, pois o manual não informa isso. A necessidade documentada é a informatização do controle básico.

## 3. Problema identificado

### 3.1. Declaração do problema

A Baozi Store precisa de uma forma informatizada e centralizada de registrar e consultar os dados básicos de seus clientes, dos produtos comercializados e dos pedidos realizados. Sem esse controle em uma aplicação, o negócio não dispõe, no escopo descrito pelo manual, de um sistema próprio para manter essas informações relacionadas e recuperá-las por operações padronizadas.

### 3.2. Decomposição do problema

A necessidade pode ser dividida em três partes:

1. **Controle de clientes:** registrar os dados básicos de cada cliente e permitir sua consulta.
2. **Controle de produtos:** registrar os dados do produto comercializado e permitir sua consulta.
3. **Registro de pedidos:** registrar qual cliente comprou qual produto e em que quantidade, mantendo a relação entre essas informações.

**[Análise]** O problema central não é criar uma loja virtual completa. É oferecer uma API que mantenha os cadastros básicos e registre pedidos simples, conforme o escopo acadêmico definido.

## 4. Objetivo do sistema

### 4.1. Objetivo geral

Desenvolver uma API REST para a Baozi Store que permita cadastrar, consultar, listar e excluir clientes, produtos e pedidos, mantendo os dados de cada pedido associados ao cliente, ao produto e à quantidade comprada.

**[Manual]** O objetivo acadêmico é desenvolver uma API REST simples utilizando Java e Spring Boot, seguindo os princípios de APIs REST e a arquitetura MVC do Spring.

**Referência:** manual, p. 1, seção “Objetivo do Trabalho”. As operações específicas são detalhadas na p. 3.

### 4.2. Resultados esperados

Ao final, espera-se que a aplicação permita:

- manter registros de clientes;
- manter registros de produtos;
- registrar pedidos simples;
- relacionar cada pedido a um cliente e a um produto;
- informar a quantidade comprada em cada pedido;
- consultar os registros por identificador e listar os registros de cada entidade.

A exclusão também faz parte do conjunto mínimo de endpoints indicado no manual. A atualização por `PUT` é opcional e será decidida posteriormente.

## 5. Ator e usuários envolvidos

### 5.1. Ator principal

**[Manual]** Para o Diagrama de Caso de Uso, a professora determina que o ator principal seja identificado como **“Usuário da API”**.

**Referência:** manual, p. 4, seção “Diagrama caso de uso”.

### 5.2. Interpretação do ator

**[Análise]** O Usuário da API é a pessoa ou sistema externo que envia requisições à API para executar operações de cadastro, consulta, listagem e exclusão. Pode representar, por exemplo, o responsável pela operação da loja utilizando uma ferramenta cliente ou outra aplicação.

O manual não define cargos, quantidade de usuários, autenticação ou perfis de permissão. Portanto, não vamos afirmar que existe um administrador, vendedor ou cliente final autenticado no sistema.

### 5.3. Cliente da loja não é necessariamente o ator da API

O **Cliente** é uma entidade cujos dados são mantidos pela aplicação. Isso não significa que o cliente da loja seja quem acessa diretamente a API. O ator acadêmico indicado para o diagrama é o Usuário da API.

## 6. Informações que o sistema precisa controlar

Os campos abaixo são os atributos sugeridos no manual. Nesta fase, eles são tratados como referência de informação do domínio; os detalhes de implementação e mapeamento serão tratados nas fases seguintes.

### 6.1. Cliente

| Informação | Tipo indicado | Significado no contexto |
|---|---|---|
| `id` | `Long` | Identificador do cliente. |
| `nome` | `String` | Nome do cliente. |
| `clienteDesde` | `LocalDate` | Data desde a qual o cliente está cadastrado. |

### 6.2. Produto

| Informação | Tipo indicado | Significado no contexto |
|---|---|---|
| `id` | `Long` | Identificador do produto. |
| `nome` | `String` | Nome do produto comercializado. |
| `preco` | `BigDecimal` | Preço do produto. |
| `estoque` | `Boolean` | Indicador booleano denominado estoque no manual. |

**Atenção:** o tipo `Boolean` indica um valor verdadeiro/falso. O manual não define esse campo como quantidade de unidades em estoque nem explica exatamente como ele deve afetar a realização de pedidos.

### 6.3. Pedido

| Informação | Tipo indicado | Significado no contexto |
|---|---|---|
| `id` | `Long` | Identificador do pedido. |
| `clienteId` | `Long` | Identificador do cliente associado ao pedido. |
| `produtoId` | `Long` | Identificador do produto associado ao pedido. |
| `quantidade` | `Integer` | Quantidade de unidades compradas. |

**Referência:** manual, p. 2–3, DER simplificado e seção “Entidades Obrigatórias”.

## 7. Relacionamentos e estrutura conceitual

### 7.1. O que cada pedido representa

**[Manual]** Cada pedido contém:

- o cliente que comprou;
- o produto comprado;
- a quantidade comprada.

O texto do estudo de caso também especifica que um cliente compra um único produto em determinada quantidade por pedido.

**Referência:** manual, p. 1–2.

### 7.2. Leitura do DER fornecido

**[Análise da figura do manual]** O DER simplificado apresenta três entidades: `CLIENTE`, `PRODUTO` e `PEDIDO`. O pedido possui os identificadores de cliente e produto, além da quantidade.

A notação do diagrama indica que:

- cada pedido está associado a um cliente;
- um cliente pode estar associado a nenhum ou a vários pedidos;
- cada pedido está associado a um produto;
- um produto pode estar associado a nenhum ou a vários pedidos.

Em termos conceituais, isso representa dois relacionamentos de um-para-muitos: Cliente–Pedido e Produto–Pedido.

**Referência:** manual, p. 2, figura “DER (Diagrama Entidade Relacionamento) simplificado”.

### 7.3. Representação resumida

```text
CLIENTE (1) ───── (0..N) PEDIDO
PRODUTO (1) ───── (0..N) PEDIDO

PEDIDO: cliente + produto + quantidade
```

A representação acima resume a interpretação do DER: cada ocorrência de Pedido aponta para um Cliente e um Produto; clientes e produtos podem aparecer em vários pedidos.

**Nota:** a forma exata de mapear esses relacionamentos nas classes Java/JPA será decidida no planejamento técnico. Nesta fase, preservamos o significado conceitual do diagrama da professora.

## 8. Fluxo operacional básico identificado

O manual não descreve um procedimento operacional completo passo a passo. O fluxo abaixo é uma **organização lógica mínima**, derivada dos dados e operações que ele exige:

1. O Usuário da API cadastra o cliente.
2. O Usuário da API cadastra o produto comercializado.
3. O Usuário da API registra um pedido, informando o identificador do cliente, o identificador do produto e a quantidade.
4. O sistema armazena o pedido relacionado ao cliente e ao produto.
5. O Usuário da API pode consultar um registro específico ou listar os registros.
6. O Usuário da API pode excluir registros por identificador, conforme os endpoints obrigatórios.

**[Decisão de projeto]** O pedido deverá referenciar cliente e produto existentes. O comportamento HTTP e a mensagem para referências inexistentes serão detalhados como critérios de aceitação na Fase 2; a convenção aprovada prevê HTTP 404 para referência não encontrada.

## 9. Escopo da solução

### 9.1. Dentro do escopo mínimo

| Item | Justificativa |
|---|---|
| API REST da Baozi Store | Objetivo central do trabalho. |
| Cadastro de Cliente | Entidade e operação exigidas. |
| Cadastro de Produto | Entidade e operação exigidas. |
| Registro de Pedido simples | Funcionalidade central do estudo de caso. |
| Consulta por ID e listagem geral | Endpoints obrigatórios. |
| Exclusão por ID | Endpoint obrigatório. |
| Persistência em banco relacional | Requisito técnico obrigatório. |
| Comunicação JSON | Requisito técnico obrigatório. |
| Testes no Postman e prints | Evidência obrigatória. |
| Código-fonte em repositório | Item obrigatório da entrega. |

### 9.2. Fora do escopo mínimo do manual

Os itens abaixo **não são solicitados como requisitos da atividade**. Não serão adicionados ao escopo básico sem justificativa e decisão explícita:

- interface gráfica ou loja virtual;
- carrinho com vários produtos no mesmo pedido;
- pagamento, cobrança ou integração bancária;
- cálculo de frete e logística de entrega;
- emissão de nota fiscal;
- autenticação, autorização e perfis de acesso;
- relatórios gerenciais ou dashboards;
- gestão avançada de estoque ou movimentações;
- integração com serviços externos.

Isso não significa que tais funcionalidades sejam proibidas; significa apenas que o manual não as exige para cumprir o trabalho.

## 10. Restrições conhecidas do trabalho

As restrições técnicas e de entrega identificadas nesta análise são:

1. A aplicação deve ser uma API REST simples para o caso Baozi Store.
2. O contexto inicial da loja considera apenas um tipo de pão.
3. Um pedido contém um único produto, um cliente e uma quantidade.
4. As tecnologias obrigatórias incluem Java, Spring Boot, Spring Data JPA, banco relacional e JSON nos endpoints.
5. A arquitetura mínima deve conter os pacotes `model`, `repository` e `controller`.
6. O trabalho deve apresentar testes no Postman com capturas de tela.
7. O relatório deve conter situação fictícia, Diagrama de Caso de Uso, especificação da API, prints e link do repositório.

**Referência:** manual, p. 1–5. Os critérios de avaliação e a advertência sobre os requisitos técnicos constam na p. 6.

## 11. Ambiguidades discutidas e decisões aprovadas

Os pontos abaixo não estavam totalmente esclarecidos no manual. Foram discutidos e aprovados como decisões complementares do projeto em 13/12/2026. Eles não devem ser apresentados como exigências textuais da professora.

| ID | Ponto analisado | Decisão aprovada | Efeito esperado |
|---|---|---|---|
| DEC01 | Significado do campo `estoque` (`Boolean`). | Representa disponibilidade para venda: `true` = disponível; `false` = indisponível. | Não adicionar campo `comercializavel` e não interpretar o Boolean como quantidade física. |
| DEC02 | Quantidade do pedido. | Deve ser um inteiro maior que zero. | Rejeitar zero, negativos e valores não inteiros. |
| DEC03 | Pedido de produto indisponível. | Não permitir novo pedido quando `estoque = false`. | Validar disponibilidade ao criar pedido. |
| DEC04 | Exclusão de Cliente/Produto associado a Pedido. | Bloquear a exclusão se existirem pedidos associados. | Preservar integridade referencial; responder HTTP 409. |
| DEC05 | Origem da data `clienteDesde`. | Gerar automaticamente no cadastro. | Não exigir que o consumidor envie a data no POST. |
| DEC06 | Cadastro de produtos. | Permitir cadastrar produtos desde o início; não limitar a API a um único cadastro. | O cenário inicial de demonstração usará um tipo de Baozi, mas a API poderá cadastrar outros produtos. |
| DEC07 | Dados iniciais do banco. | Banco inicia sem dados de negócio; não implementar Seed nem ferramenta de migração versionada. | Cadastros serão realizados manualmente via API/Postman; as tabelas terão inicialização simples por JPA/Hibernate. |
| DEC08 | Códigos HTTP. | Adotar 200, 201, 204, 400, 404 e 409 conforme o cenário. | Documentar a convenção como decisão de projeto, não como exigência do manual. |
| DEC09 | Registro de decisões arquiteturais. | Utilizar ADR simplificado somente para decisões arquiteturais relevantes. | Evitar burocracia e não registrar regras de negócio comuns como ADR. |

### 11.1. Convenção HTTP aprovada

| Código | Uso previsto |
|---|---|
| 200 OK | Consulta/listagem concluída com resposta. |
| 201 Created | Recurso criado. |
| 204 No Content | Exclusão concluída sem corpo. |
| 400 Bad Request | Dados da requisição inválidos, como quantidade zero ou negativa. |
| 404 Not Found | Recurso ou referência de cliente/produto não encontrada. |
| 409 Conflict | Conflito com o estado atual, como pedido de produto indisponível ou exclusão de registro relacionado a pedidos. |

O manual não define esses códigos por cenário. Esta tabela registra a convenção escolhida para a implementação.

### 11.2. Pontos que serão detalhados nas fases seguintes

Estes itens não impedem o encerramento da análise do problema; pertencem à especificação de requisitos ou ao planejamento técnico:

- definir se o preço deverá obrigatoriamente ser maior que zero;
- detalhar mensagens e formato JSON dos erros;
- escolher o banco entre MySQL, MariaDB ou H2;
- decidir o mapeamento dos relacionamentos nas classes JPA;
- decidir se o PUT opcional será implementado;
- decidir se será produzido Diagrama de Classes complementar.

### 11.3. Separação entre manual e decisões do projeto

O manual é a fonte das exigências acadêmicas. As decisões DEC01–DEC09 são complementos aprovados para orientar a solução e manter sua consistência. A implementação deverá cumprir o manual sem atribuir à professora regras que ela não especificou.

## 12. Cenário fictício de referência para a entrega

O manual solicita que a descrição da situação fictícia inclua um cliente cujo nome seja o nome do aluno seguido do RU, um produto e um pedido. Também determina que as informações descritas estejam presentes nos prints do Postman.

### Rascunho de cenário

A Baozi Store é uma pequena loja que comercializa pãozinho chinês e deseja informatizar o controle básico de seus clientes, produtos e pedidos. Para utilizar o sistema, um cliente identificado como **[NOME DO ALUNO][RU]** é cadastrado. A loja possui o produto **Baozi Tradicional**, com preço unitário fictício de **R$ 8,00**. Em seguida, esse cliente realiza um pedido de **5 unidades** do produto. O sistema registra o cliente, o produto e a quantidade solicitada.

**Observações:**
- O nome e o RU devem ser preenchidos com os dados corretos do aluno antes da versão final.
- O nome do produto, o preço e a quantidade acima são dados fictícios escolhidos para criar um exemplo verificável; o manual não fixa esses valores.
- O mesmo cliente, produto e pedido deverão ser utilizados de forma coerente nos testes do Postman e na descrição do PDF.

**Referência:** manual, p. 4, item “O que deve constar no PDF”, situação fictícia e modelo de texto. A exigência de correspondência com os prints aparece na mesma página.

## 13. Conclusão da análise

A análise identifica que o trabalho consiste em desenvolver uma API REST de escopo reduzido para apoiar o controle básico da Baozi Store. O núcleo do domínio é formado por Cliente, Produto e Pedido. O Pedido liga um cliente a um único produto e registra a quantidade comprada.

A solução não deve ser confundida com um sistema completo de comércio eletrônico. O foco é manter os cadastros básicos e permitir as operações REST exigidas pela professora, utilizando as tecnologias e a organização mínima indicadas no manual.

A análise identificou ambiguidades centrais e elas foram resolvidas por meio das decisões DEC01–DEC09, aprovadas em 13/12/2026. Os detalhes de validação, contrato de erro e decisões técnicas que pertencem às próximas fases permanecem encaminhados para a Fase 2 ou Fase 3, sem impedir o encerramento desta análise.

## 14. Critério de encerramento da Fase 1

- [x] Contexto da Baozi Store identificado a partir do manual.
- [x] Necessidade/problema descrito sem inventar o processo atual da loja.
- [x] Objetivo geral da API registrado.
- [x] Ator principal identificado como “Usuário da API”, conforme o manual.
- [x] Entidades, atributos e dados do pedido identificados.
- [x] Relacionamentos do DER interpretados e registrados.
- [x] Escopo mínimo e itens não solicitados delimitados.
- [x] Restrições técnicas e de entrega registradas.
- [x] Ambiguidades centrais discutidas e decisões DEC01–DEC09 aprovadas.
- [x] Pontos técnicos que pertencem às fases seguintes separados das ambiguidades da análise.

**Resultado:** Fase 1 concluída. Próxima etapa: **Fase 2 — Engenharia de Requisitos**, formalizando RF, RNF, regras de negócio e critérios de aceitação com rastreabilidade ao manual e às decisões de projeto.

## 15. Referência bibliográfica

KANASHIRO, Luciane. *Trabalho de Desenvolvimento Web Back End — API REST Baozi Store*. Material da atividade prática da disciplina Desenvolvimento Web Back-End, UNINTER. PDF fornecido para a atividade, 6 p. Consultar especialmente p. 1–4 para esta fase.
