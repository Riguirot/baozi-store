# Fase 2 — Engenharia de Requisitos | Baozi Store

**Projeto:** API REST Baozi Store  
**Disciplina:** Desenvolvimento Web Back-End — UNINTER  
**Base principal:** `TRABALHO DE DESENVOLVIMENTO WEB BACK_2026.pdf`  
**Fase anterior:** Fase 1 — Análise do Problema (concluída; decisões DEC01–DEC09 aprovadas em 13/12/2026).  
**Status deste documento:** Fase 2 concluída em 13/12/2026; requisitos funcionais, restrições técnicas, regras de negócio, critérios de aceitação e requisitos de entrega revisados e aprovados.

---

## 1. Objetivo desta fase

Transformar o estudo de caso e as decisões aprovadas na Fase 1 em requisitos claros, identificados e verificáveis. A especificação distingue exigências explícitas do manual, requisitos derivados para que essas exigências funcionem e decisões complementares do projeto.

Este documento registra a especificação aprovada para a Fase 2. Detalhes de implementação e do contrato JSON que dependem da escolha técnica serão desenvolvidos na Fase 3.

## 2. Convenção de origem e rastreabilidade

Cada requisito recebe uma classificação de origem:

- **[M] Manual:** exigência expressa no PDF da professora.
- **[D] Derivado:** requisito necessário ou diretamente decorrente do modelo e das funcionalidades descritas no manual.
- **[P] Projeto aprovado:** decisão complementar aprovada na Fase 1.
- **[PROP] Proposta:** recomendação ainda não aprovada.

### Referência ao manual

| Referência | Conteúdo do PDF |
|---|---|
| M1 — p. 1 | Objetivo da atividade, tecnologias citadas e descrição da Baozi Store; cadastro de clientes/produtos e registro de pedidos simples. |
| M2 — p. 2 | Dados que compõem o pedido e DER simplificado. |
| M3 — p. 2–3 | Entidades e atributos sugeridos de Produto, Cliente e Pedido. |
| M4 — p. 3 | POST, GET por ID, GET geral e DELETE obrigatórios; PUT opcional; testes Postman. |
| M5 — p. 4 | Conteúdo do PDF: situação fictícia com cliente nome+RU, produto e pedido; Diagrama de Caso de Uso com ator Usuário da API. |
| M6 — p. 4–5 | Especificação da API e evidências de POST, GET geral, GET por ID e DELETE; link do repositório. |
| M7 — p. 5 | Java, Spring Boot, Spring Data JPA, banco relacional, JSON e arquitetura MVC com pacotes mínimos. |
| M8 — p. 6 | Critérios de avaliação e alerta de que a ausência de requisitos técnicos obrigatórios zera o trabalho. |

---

## 3. Requisitos funcionais (RF)

Requisitos funcionais descrevem as operações que a API deverá disponibilizar. O manual determina quatro operações obrigatórias por entidade: criação, consulta por ID, listagem e exclusão. O PUT aparece como opcional. Como decisão complementar, foi aprovado implementar atualização somente para Produto, para permitir alterar seus dados e seu indicador Boolean de disponibilidade. Não serão implementados PUT para Cliente e Pedido.

| ID | Requisito funcional | Origem | Verificação principal |
|---|---|---|---|
| RF01 | A API deve permitir cadastrar um cliente. | [M] M1, M4 | Enviar POST válido e verificar a criação do cliente. |
| RF02 | A API deve permitir consultar um cliente pelo identificador. | [M] M4 | Consultar um ID existente e verificar os dados retornados. |
| RF03 | A API deve permitir listar os clientes cadastrados. | [M] M4 | Solicitar a listagem e verificar a coleção retornada. |
| RF04 | A API deve permitir excluir um cliente pelo identificador. | [M] M4 | Excluir um cliente que não possua pedidos associados. |
| RF05 | A API deve permitir cadastrar um produto. | [M] M1, M4 | Enviar POST válido e verificar a criação do produto. |
| RF06 | A API deve permitir consultar um produto pelo identificador. | [M] M4 | Consultar um ID existente e verificar os dados retornados. |
| RF07 | A API deve permitir listar os produtos cadastrados. | [M] M4 | Solicitar a listagem e verificar a coleção retornada. |
| RF08 | A API deve permitir excluir um produto pelo identificador. | [M] M4 | Excluir um produto que não possua pedidos associados. |
| RF09 | A API deve permitir registrar um pedido associado a um cliente, a um produto e a uma quantidade. | [M] M1, M2, M3 | Enviar POST de pedido com referências válidas e quantidade permitida. |
| RF10 | A API deve permitir consultar um pedido pelo identificador. | [M] M4 | Consultar um ID existente e verificar cliente, produto e quantidade associados. |
| RF11 | A API deve permitir listar os pedidos cadastrados. | [M] M4 | Solicitar a listagem e verificar a coleção retornada. |
| RF12 | A API deve permitir excluir um pedido pelo identificador. | [M] M4 | Excluir um pedido existente e verificar sua remoção. |
| RF13 | A API deve permitir atualizar um produto pelo identificador, incluindo seu indicador `estoque`. | [M] M4 (opcional) + [P] decisão aprovada na Fase 2 | Atualizar um produto existente de indisponível para disponível (ou vice-versa) e confirmar a alteração por consulta. |

### 3.1. Operação de atualização de Produto (PUT)

O manual classifica `PUT /{id}` como opcional (M4). Foi aprovada a implementação de `PUT /produtos/{id}` como complemento às doze operações obrigatórias. A operação permitirá atualizar os dados do produto, incluindo `estoque`, para que um produto possa existir no catálogo mesmo quando estiver indisponível e sua disponibilidade possa ser alterada posteriormente.

O PUT não representa controle quantitativo de estoque: não haverá quantidade física disponível, entradas, saídas, baixas automáticas ou histórico de movimentações. Não serão implementados PUT para Cliente ou Pedido. O formato exato do corpo da requisição será definido na Fase 3.

---

## 4. Requisitos não funcionais e restrições técnicas (RNF)

Nesta atividade, o manual usa a seção “Requisitos Técnicos Obrigatórios”. Os itens abaixo são restrições tecnológicas/arquiteturais verificáveis, ainda que não descrevam características clássicas de qualidade como desempenho ou disponibilidade.

| ID | Requisito não funcional / restrição | Origem | Verificação |
|---|---|---|---|
| RNF01 | A aplicação deve ser desenvolvida em Java. | [M] M7 | Conferir linguagem e configuração do projeto. |
| RNF02 | A aplicação deve utilizar Spring Boot. | [M] M7 | Conferir dependências e inicialização da aplicação. |
| RNF03 | A persistência deve utilizar Spring Data JPA. | [M] M7 | Conferir dependências e interfaces Repository. |
| RNF04 | A aplicação deve utilizar um banco de dados relacional; o manual aceita MySQL, MariaDB ou H2. | [M] M7 | Conferir configuração e persistência dos registros. |
| RNF05 | Os endpoints devem utilizar JSON para entrada e/ou saída de dados. | [M] M7 | Executar requisições e conferir `Content-Type` e payloads. |
| RNF06 | A aplicação deve seguir o padrão MVC do Spring. | [M] M7 | Inspecionar a separação de responsabilidades no código. |
| RNF07 | A estrutura mínima deve conter os pacotes `model`, `repository` e `controller`. | [M] M7 | Conferir a estrutura do projeto. |

**Não especificado no manual:** metas de desempenho, disponibilidade, escalabilidade, autenticação, autorização, criptografia de transporte, logging avançado e cobertura automatizada. Não serão inventadas metas para esses atributos nesta atividade. Medidas básicas de validação e integridade são tratadas nas regras de negócio abaixo.

---

## 5. Regras de negócio (RN)

As regras são separadas entre as que vêm diretamente do manual e as decisões complementares aprovadas na Fase 1.

### 5.1. Regras apoiadas diretamente pelo manual

| ID | Regra | Origem |
|---|---|---|
| RN01 | Cada pedido deve identificar o cliente que realizou a compra. | [M] M2, M3 |
| RN02 | Cada pedido deve identificar o produto comprado. | [M] M2, M3 |
| RN03 | Cada pedido deve registrar a quantidade comprada. | [M] M2, M3 |
| RN04 | Cada pedido representa a compra de um único produto por um cliente, em determinada quantidade. | [M] M1, M2 |
| RN05 | O cenário de negócio descrito no manual considera inicialmente um tipo de pão. | [M] M1 |

### 5.2. Regras complementares aprovadas na Fase 1

| ID | Regra | Origem | Comportamento esperado |
|---|---|---|---|
| RN06 | A quantidade do pedido deve ser um número inteiro maior que zero. | [P] DEC02 | Rejeitar quantidade zero ou negativa. |
| RN07 | O campo `estoque` representa a disponibilidade do produto para venda: `true` = disponível e `false` = indisponível. | [P] DEC01 | Não criar um segundo campo para disponibilidade comercial. |
| RN08 | Não deve ser registrado pedido para produto com `estoque = false`. | [P] DEC03 | Rejeitar a criação do pedido e responder HTTP 409. |
| RN09 | O campo `clienteDesde` deve ser preenchido automaticamente no cadastro do cliente. | [P] DEC05 | O consumidor da API não precisa informar a data no POST. |
| RN10 | Não permitir excluir cliente que possua pedidos associados. | [P] DEC04 | Impedir a exclusão e responder HTTP 409. |
| RN11 | Não permitir excluir produto que possua pedidos associados. | [P] DEC04 | Impedir a exclusão e responder HTTP 409. |
| RN12 | O cadastro de pedido deve referenciar cliente e produto existentes. | [D] DER da M2 e atributos de M3; coerente com DEC08 | Se uma referência não existir, rejeitar a criação e responder HTTP 404. |
| RN13 | A API deve permitir cadastrar produtos desde o início e não deve limitar tecnicamente o cadastro a um único produto. | [P] DEC06 | O cenário inicial usará um Baozi; a API continuará aceitando novos produtos. |
| RN14 | O preço do produto deve ser maior que zero. | [P] aprovada na revisão da Fase 2 | Evita preço nulo, zero ou negativo. |
| RN15 | O nome de Cliente e Produto deve ser obrigatório e não pode conter apenas espaços. | [P] aprovada na revisão da Fase 2 | Evita registros sem identificação útil. |
| RN16 | O cadastro de Produto no catálogo não depende de o produto estar disponível para venda. | [P] decisão aprovada na revisão da Fase 2 | Deve ser possível manter um produto cadastrado com `estoque = false`. |
| RN17 | A disponibilidade do Produto poderá ser alterada por `PUT /produtos/{id}`. | [P] decisão aprovada na revisão da Fase 2; PUT permitido como opcional em M4 | Alterar o indicador de disponibilidade não equivale a controlar quantidades ou movimentações físicas. |
| RN18 | No cadastro de Produto, o campo `estoque` terá valor padrão `false`; somente quando o cliente da API informar explicitamente o Boolean `true` o produto será cadastrado como disponível. | [P] DEC11, aprovada em 13/12/2026 | Se `estoque` for omitido ou enviado como `false`, o produto será persistido como indisponível. Se enviado como `true`, será persistido como disponível. Valores de tipo incompatível com Boolean devem ser rejeitados como requisição inválida. |
| RN19 | O pedido deve registrar `valorTotal`, calculado pelo servidor como preço vigente do produto × quantidade no momento da criação. | [P] ADR-005, acrescentada na Fase 3 | O total é persistido e não muda se o preço do produto for alterado depois. O consumidor da API não informa esse valor. |

### 5.3. Regra aprovada para o valor padrão de `estoque`

O campo `estoque` é opcional no corpo do POST de Produto. A regra aprovada é **somente `true` explícito habilita a disponibilidade**:

- Se o campo for omitido, o sistema deverá gravar `false`.
- Se o campo for enviado como `false`, o sistema deverá gravar `false`.
- Se o campo for enviado como `true`, o sistema deverá gravar `true`.
- Se for enviado um valor de tipo incompatível com Boolean, a requisição deverá ser rejeitada como inválida (HTTP 400).

Essa definição não cria controle quantitativo de estoque. O campo continua representando exclusivamente a disponibilidade do produto para venda.

Não serão adicionadas regras para nomes únicos, limite máximo de quantidade, desconto ou baixa de estoque físico, pois o manual não fornece requisitos para isso. O cálculo do total do pedido, inicialmente fora desta especificação, foi acrescentado na Fase 3 como decisão de projeto (RN19 e [ADR-005](../ADRs/ADR-005_Valor_Total_do_Pedido.md)).

---

## 6. Requisitos de entrega e evidências (RD)

Estes requisitos descrevem o que deve constar no material entregue. Eles não são funcionalidades executadas pela API, mas são obrigatórios para a atividade.

| ID | Requisito de entrega | Origem | Evidência/critério |
|---|---|---|---|
| RD01 | O PDF deve conter uma situação fictícia com um cliente cujo nome seja o nome do aluno seguido do RU, um produto e um pedido. | [M] M5 | A narrativa deve corresponder aos dados usados nos testes. |
| RD02 | O PDF deve conter um Diagrama de Caso de Uso UML com o ator principal “Usuário da API” e os casos de uso relacionados ao CRUD de Cliente, Produto e Pedido. | [M] M5 | Diagrama legível e coerente com as funcionalidades implementadas. |
| RD03 | O PDF deve especificar as entidades criadas, os campos de cada entidade e os endpoints implementados. | [M] M6 | Tabelas de entidades/campos e endpoints reais. |
| RD04 | O PDF deve conter prints do Postman demonstrando POST de cada entidade, GET geral, GET por ID e DELETE. | [M] M4, M6 | Capturas legíveis das requisições e respectivas respostas. |
| RD05 | O PDF deve conter o link do repositório com o código-fonte. | [M] M6 | Link acessível ao repositório entregue. |
| RD06 | O repositório deve permitir que outra pessoa obtenha o código e siga instruções suficientes para executar a aplicação. | [D] M6 e requisito prático de reprodutibilidade | README com pré-requisitos, configuração e comando de execução. |

### 6.1. Observação sobre os prints do Postman

O manual exige evidências de criação, listagem, consulta por ID e exclusão. Para que a comprovação fique completa, a coleção de testes deverá demonstrar essas operações para Cliente, Produto e Pedido, além dos cenários de regra de negócio que forem aprovados.

A sequência de exclusão deve respeitar os relacionamentos: excluir primeiro os pedidos e, depois, clientes e produtos que não tenham mais pedidos associados. Também é útil registrar tentativas de exclusão bloqueadas (HTTP 409) antes de excluir o pedido, como evidência da regra de integridade.

---

## 7. Convenção de respostas HTTP

A convenção foi aprovada como decisão de projeto DEC08; não é uma tabela fornecida pela professora.

| Código | Uso previsto | Exemplo |
|---|---|---|
| 200 OK | Consulta/listagem concluída ou atualização concluída com representação do recurso. | GET por ID, GET geral ou PUT de Produto. |
| 201 Created | Recurso criado. | POST de Cliente, Produto ou Pedido. |
| 204 No Content | Exclusão concluída sem corpo de resposta. | DELETE bem-sucedido. |
| 400 Bad Request | Dados enviados não atendem às validações. | Quantidade igual a zero ou negativa. |
| 404 Not Found | Recurso ou referência necessária não existe. | ID consultado inexistente ou cliente/produto não encontrado ao criar pedido. |
| 409 Conflict | Operação conflita com o estado atual do sistema. | Pedido de produto indisponível ou exclusão de cliente/produto associado a pedido. |

A estrutura exata do JSON de erro, os nomes de campos e os exemplos completos de requisição/resposta serão especificados junto do contrato da API na Fase 3. Nesta fase, ficam definidos os cenários e os códigos esperados.

---

## 8. Critérios de aceitação

Os critérios de aceitação permitem verificar objetivamente se os requisitos foram atendidos. Os critérios a seguir formam a base de testes funcionais; os valores de payload e os caminhos exatos dos recursos serão definidos no contrato da API.

| ID | Critério de aceitação | Resultado esperado |
|---|---|---|
| CA01 | Cadastrar cliente com dados válidos. | HTTP 201; cliente persistido e identificável. `clienteDesde` gerado automaticamente. |
| CA02 | Consultar cliente existente por ID. | HTTP 200; dados do cliente retornados. |
| CA03 | Listar clientes. | HTTP 200; coleção de clientes retornada, inclusive coleção vazia se não houver registros. |
| CA04 | Excluir cliente sem pedidos associados. | HTTP 204; cliente deixa de ser consultável. |
| CA05 | Consultar ID de cliente inexistente. | HTTP 404. |
| CA06 | Cadastrar produto com dados válidos, omitindo `estoque`. | HTTP 201; produto persistido com `estoque = false` por padrão. |
| CA07 | Consultar produto existente por ID. | HTTP 200; dados do produto retornados. |
| CA08 | Listar produtos. | HTTP 200; coleção de produtos retornada. |
| CA09 | Excluir produto sem pedidos associados. | HTTP 204; produto deixa de ser consultável. |
| CA10 | Consultar ID de produto inexistente. | HTTP 404. |
| CA11 | Cadastrar pedido com cliente existente, produto existente disponível e quantidade positiva. | HTTP 201; pedido persistido com cliente, produto e quantidade corretos. |
| CA12 | Tentar cadastrar pedido com quantidade zero ou negativa. | HTTP 400; pedido não deve ser persistido. |
| CA13 | Tentar cadastrar pedido com cliente inexistente. | HTTP 404; pedido não deve ser persistido. |
| CA14 | Tentar cadastrar pedido com produto inexistente. | HTTP 404; pedido não deve ser persistido. |
| CA15 | Tentar cadastrar pedido para produto com `estoque = false`. | HTTP 409; pedido não deve ser persistido. |
| CA16 | Consultar pedido existente por ID. | HTTP 200; associação com cliente e produto, e quantidade, devem ser verificáveis. |
| CA17 | Listar pedidos. | HTTP 200; coleção de pedidos retornada. |
| CA18 | Excluir pedido existente. | HTTP 204; pedido deixa de ser consultável. |
| CA19 | Excluir cliente que ainda possui pedido associado. | HTTP 409; cliente e pedido permanecem no banco. |
| CA20 | Excluir produto que ainda possui pedido associado. | HTTP 409; produto e pedido permanecem no banco. |
| CA21 | Excluir registro inexistente. | HTTP 404. |
| CA22 | Reiniciar a aplicação e listar os registros. | HTTP 200 com coleções vazias: o H2 em memória, escolhido na Fase 3, descarta os dados ao encerrar a aplicação. |
| CA23 | Atualizar um produto existente por `PUT /produtos/{id}`, alterando seus dados e/ou `estoque`. | HTTP 200; consulta posterior deve apresentar os valores atualizados. |
| CA24 | Verificar que um produto com `estoque = false` não aceita pedido e que, após alterar para `true` via PUT, aceita um pedido válido. | Com `false`, POST de Pedido responde HTTP 409; depois do PUT para `true`, um POST válido de Pedido responde HTTP 201. |
| CA25 | Cadastrar Produto omitindo o campo `estoque`. | HTTP 201; resposta e consulta posterior devem apresentar `estoque = false`. |
| CA26 | Cadastrar Produto informando explicitamente `estoque = true`. | HTTP 201; resposta e consulta posterior devem apresentar `estoque = true`. |
| CA27 | Cadastrar pedido de 5 unidades de um produto disponível com preço de R$ 8,00. | HTTP 201; resposta e consulta posterior devem apresentar `valorTotal = 40.00`. |
| CA28 | Alterar o preço do produto via PUT depois de criado o pedido e consultar o pedido novamente. | HTTP 200; `valorTotal` do pedido permanece inalterado. |

**Observação:** CA22 é um critério técnico recomendado, não uma exigência expressa no manual. Foi atualizado após a escolha do H2 em memória na Fase 3. Durante uma mesma execução, os dados permanecem disponíveis; por isso, os prints do Postman devem ser feitos sem reiniciar a aplicação.

---

## 9. Restrições e itens fora do escopo

| ID | Restrição / exclusão | Origem |
|---|---|---|
| RE01 | Um pedido contém somente um produto. | [M] M1–M2 |
| RE02 | O cenário fictício inicial utilizará um tipo de pão, embora a API possa cadastrar mais produtos. | [M] M1 + [P] DEC06 |
| RE03 | Implementar PUT somente para Produto; PUT para Cliente e Pedido permanece fora do escopo. | [M] M4 (PUT opcional) + [P] decisão aprovada na Fase 2 |
| RE04 | Não será desenvolvida interface gráfica; o foco é a API REST e sua validação via Postman. | Escopo da atividade em M1, M4 e M6 |
| RE05 | Não implementar Seed, Flyway, Liquibase ou scripts de migração versionada. | [P] DEC07 |
| RE06 | O banco inicia sem registros de negócio; os cadastros de teste serão feitos pela API. | [P] DEC07 |
| RE07 | Não incluir pagamento, frete, autenticação, carrinho com múltiplos produtos, quantidade física em estoque, entradas/saídas, baixa automática ou histórico de movimentações. O campo `estoque` será apenas um indicador Boolean de disponibilidade. | Fora do escopo mínimo identificado na Fase 1. |

---

## 10. Pendências e encaminhamentos para a Fase 3

**Não há pendências bloqueantes para a Fase 2.** A regra de valor padrão do campo `estoque` foi aprovada e registrada como RN18/DEC11.

Os itens abaixo permanecem para detalhamento técnico na Fase 3; não impedem o encerramento da Engenharia de Requisitos:

1. Definir o contrato JSON completo de entrada e saída para POST e PUT, incluindo exemplos de payload e resposta.
2. Definir se o PUT de Produto será implementado como substituição integral do recurso ou com outra estratégia compatível com o contrato definido.
3. Escolher o banco de dados e, a partir dele, confirmar a configuração de persistência considerada no CA22.
4. Definir mapeamento JPA e detalhes técnicos de validação e serialização.

Esses encaminhamentos refinam a solução técnica, sem reabrir as regras de negócio aprovadas nesta fase.

## 11. Critério de conclusão da Fase 2

A Fase 2 foi concluída em 13/12/2026. Os critérios de conclusão foram atendidos:

- [x] Requisitos funcionais obrigatórios identificados e rastreados ao manual.
- [x] Requisitos técnicos não funcionais e restrições obrigatórias identificados e rastreados.
- [x] Regras de negócio do manual separadas das decisões complementares do projeto.
- [x] Decisões complementares necessárias aprovadas, incluindo a regra padrão do campo `estoque` (DEC11/RN18).
- [x] Critérios de aceitação definidos para os fluxos principais e cenários de erro.
- [x] Requisitos de entrega e evidências exigidas no PDF contemplados.

O detalhamento do contrato JSON, da estratégia de persistência e das associações JPA pertence à Fase 3 e não constitui pendência da Engenharia de Requisitos.

## 12. Fontes

1. **KANASHIRO, Luciane.** *Trabalho de Desenvolvimento Web Back End — API REST Baozi Store*. Material da atividade prática da disciplina Desenvolvimento Web Back-End, UNINTER. Arquivo fornecido: `TRABALHO DE DESENVOLVIMENTO WEB BACK_2026.pdf`, 6 páginas.
2. **UNINTER.** *Atividade Prática — Modelo*. Arquivo fornecido: `ATIVIDADE PRATICA - MODELO.docx`, 2 páginas.
3. **Documento do projeto:** `Plano_de_Trabalho_Baozi_Store.md`.
4. **Documento do projeto:** `Fase_1_Analise_do_Problema_Baozi_Store.md`.
