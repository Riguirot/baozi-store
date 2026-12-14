# Plano de Trabalho — API REST Baozi Store

**Disciplina:** Desenvolvimento Web Back-End  
**Instituição:** Centro Universitário Internacional UNINTER  
**Base principal:** *Trabalho de Desenvolvimento Web Back End — API REST Baozi Store*, material da professora Luciane Kanashiro, Me.  
**Modelo de entrega:** `ATIVIDADE PRATICA - MODELO.docx`  
**Status:** Documento de trabalho ativo — Fases 1 a 4 concluídas em 13/12/2026 e Fase 5 em 14/12/2026. Próxima etapa: Fase 6 — Testes e validação.

---

## 1. Finalidade deste plano

Este documento organiza o desenvolvimento da atividade prática em etapas, mantendo o trabalho alinhado ao manual fornecido pela professora. Ele funciona como um roteiro de consulta: em cada etapa, indica **o que fazer**, **qual resultado produzir**, **o que conferir** e **onde consultar a orientação original no PDF**.

A sequência de trabalho proposta é:

1. Análise do estudo de caso;
2. Engenharia de requisitos;
3. Planejamento da solução;
4. Modelagem e diagramas;
5. Implementação;
6. Testes e validação;
7. Documentação e entrega.

Essa sequência é uma **organização de trabalho proposta para conduzir o projeto**. O PDF da professora define o estudo de caso, as tecnologias, os requisitos técnicos, as evidências e os itens de entrega; ele não determina formalmente um processo de desenvolvimento dividido nessas sete fases.

## 2. Materiais de referência

### 2.1. Manual da atividade

**Arquivo:** `TRABALHO DE DESENVOLVIMENTO WEB BACK_2026.pdf`  
É a fonte principal para o escopo e os critérios da atividade.

| Parte do manual | Página do PDF | Como será utilizada |
|---|---:|---|
| Objetivo do trabalho | 1 | Delimitar o propósito da API e os conceitos que a atividade pretende exercitar. |
| Descrição do estudo de caso | 1 | Definir o contexto da Baozi Store e o problema a ser atendido. |
| Informações que compõem um pedido | 2 | Orientar os dados e os vínculos de um pedido. |
| DER simplificado | 2 | Usar como referência para entidades, atributos e relacionamentos. |
| Entidades obrigatórias e atributos sugeridos | 2–3 | Guiar a modelagem inicial de Cliente, Produto e Pedido. |
| Endpoints obrigatórios e opcional | 3 | Definir o conjunto mínimo de operações da API. |
| Testes com Postman | 3 | Planejar as primeiras evidências obrigatórias de teste. |
| Conteúdo exigido no PDF | 4–5 | Organizar o relatório final e seus anexos. |
| Requisitos técnicos obrigatórios e arquitetura mínima | 5 | Validar tecnologias e estrutura mínima do código. |
| Critérios de avaliação | 6 | Distribuir atenção e fazer a conferência final da entrega. |

### 2.2. Modelo de atividade

**Arquivo:** `ATIVIDADE PRATICA - MODELO.docx`

| Parte do modelo | Página | Como será utilizada |
|---|---:|---|
| Capa | 1 | Aplicar a identificação institucional, curso, título, nome/RU, cidade e ano. Substituir os campos destacados pelos dados corretos. |
| Estrutura do conteúdo | 2 | Manter a organização dos cinco itens solicitados: situação fictícia, diagrama de caso de uso, especificação da API, prints do Postman e link do repositório. |

O modelo DOCX serve como referência de formatação. As instruções de conteúdo e avaliação devem ser conferidas prioritariamente no PDF do manual.

---

## 3. Entendimento inicial do escopo

### 3.1. Contexto definido pela professora

A Baozi Store é uma pequena loja que vende pãozinho chinês. O negócio quer informatizar o controle básico de **clientes, produtos e pedidos**. O cenário informado no manual diz que, inicialmente, a loja trabalha com apenas um tipo de pão.

A API deverá permitir:

- cadastrar clientes;
- cadastrar produtos;
- registrar pedidos simples;
- associar cada pedido a um cliente e a um produto;
- registrar a quantidade comprada.

**Referência:** PDF da professora, p. 1–2, seções “Objetivo do Trabalho” e “Descrição do Estudo de Caso”.

### 3.2. Limites conhecidos do escopo

Com base no material da professora, o núcleo obrigatório está limitado a três entidades: `Cliente`, `Produto` e `Pedido`. O pedido representa a compra de **um único produto** por um cliente, em determinada quantidade.

O manual não exige uma interface web, autenticação, controle de pagamento, emissão de nota fiscal, cálculo de frete ou gestão avançada de estoque. Esses itens não serão incluídos no escopo inicial, a menos que uma necessidade acadêmica seja identificada e aprovada durante o planejamento. A prioridade é cumprir integralmente os requisitos expressos no manual sem ampliar desnecessariamente o projeto.

### 3.3. Entidades e atributos de referência

Os nomes podem ser alterados, conforme permitido pelo manual, mas a proposta inicial é preservar os nomes `Cliente`, `Produto` e `Pedido`.

| Entidade | Campo | Tipo indicado no manual | Observação |
|---|---|---|---|
| Cliente | `id` | `Long` | Identificador. |
| Cliente | `nome` | `String` | Nome do cliente. |
| Cliente | `clienteDesde` | `LocalDate` | Data desde a qual o cliente está cadastrado. |
| Produto | `id` | `Long` | Identificador. |
| Produto | `nome` | `String` | Nome do produto. |
| Produto | `preco` | `BigDecimal` | Preço do produto. |
| Produto | `estoque` | `Boolean` | Indicador de disponibilidade do produto para venda: `true` = disponível; `false` = indisponível. Interpretação aprovada como decisão de projeto; não representa quantidade numérica de unidades. |
| Pedido | `id` | `Long` | Identificador. |
| Pedido | `clienteId` | `Long` | Identificador do cliente associado. |
| Pedido | `produtoId` | `Long` | Identificador do produto associado. |
| Pedido | `quantidade` | `Integer` | Quantidade comprada. |

**Referência:** PDF da professora, p. 2–3, “DER (Diagrama Entidade Relacionamento) simplificado” e “Entidades Obrigatórias”.

> **Decisão aprovada na Fase 3:** no DER, `Pedido` apresenta `clienteId` e `produtoId` como referências `Long` (FK), preservando a representação da professora. Na implementação JPA e no Diagrama de Classes, esses vínculos serão representados por associações com os objetos `Cliente` e `Produto`, usando `@ManyToOne`. Assim, os modelos representam perspectivas diferentes e complementares da mesma relação.

---

## 4. Plano de execução por fases

## Fase 1 — Análise do estudo de caso

**Status:** Concluída em 13/12/2026. As ambiguidades centrais identificadas na análise foram discutidas e as decisões correspondentes foram aprovadas e registradas neste plano e no documento detalhado da Fase 1.

**Registro detalhado:** [Fase 1 — Análise do Problema: Baozi Store](Fases/Fase_1_Analise_do_Problema_Baozi_Store.md).

**Objetivo:** compreender o problema proposto antes de especificar ou implementar a solução.

### Atividades

1. Releitura das seções “Objetivo do Trabalho” e “Descrição do Estudo de Caso”.
2. Identificação do problema da Baozi Store e da necessidade de informatização.
3. Identificação do ator que interage com a API.
4. Identificação das informações que precisam ser mantidas pelo sistema.
5. Delimitação do que está dentro e fora do escopo da atividade.
6. Identificação das ambiguidades relevantes, discussão das alternativas e registro das decisões aprovadas ou encaminhadas para fases posteriores.

### Perguntas que a análise deverá responder

- Qual necessidade de negócio a API atende?
- Quem utilizará a API?
- Quais dados precisam ser registrados sobre clientes?
- Quais dados precisam ser registrados sobre produtos?
- Quais dados formam um pedido?
- Como Cliente, Produto e Pedido se relacionam?
- Quais limitações do cenário devem ser preservadas?

### Entregável

**Documento de Análise do Estudo de Caso**, contendo contexto, problema, objetivo do sistema, ator, escopo, limitações e dúvidas em aberto.

### Fonte de consulta no manual

- PDF, p. 1: “Objetivo do Trabalho”.
- PDF, p. 1: “Descrição do Estudo de Caso”.
- PDF, p. 2: descrição dos dados que cada pedido deve conter e DER simplificado.

### Critério para concluir a fase

O contexto da Baozi Store, o objetivo da API, o ator e os limites do escopo devem estar claros e registrados. As ambiguidades centrais da análise devem estar discutidas e ter decisão aprovada ou encaminhamento explícito para uma fase posterior. A Fase 1 foi concluída; a implementação continua reservada à Fase 5.

---

## Fase 2 — Engenharia de requisitos

**Status:** Concluída em 13/12/2026 — requisitos funcionais, restrições técnicas, regras de negócio, critérios de aceitação e requisitos de entrega revisados e aprovados.

**Objetivo:** transformar o estudo de caso e as decisões aprovadas na Fase 1 em requisitos verificáveis, mantendo rastreabilidade até o manual da professora.

**Registro detalhado:** [Fase 2 — Engenharia de Requisitos: Baozi Store](Fases/Fase_2_Engenharia_de_Requisitos_Baozi_Store.md).

### Escopo desta fase

1. Especificar os doze requisitos funcionais obrigatórios (POST, GET por ID, GET geral e DELETE para Cliente, Produto e Pedido), além do PUT opcional aprovado exclusivamente para Produto.
2. Registrar os requisitos técnicos obrigatórios do manual: Java, Spring Boot, Spring Data JPA, banco relacional, JSON e MVC, incluindo os pacotes mínimos `model`, `repository` e `controller`.
3. Formalizar as regras de negócio derivadas do manual e as decisões DEC01–DEC09 aprovadas na Fase 1.
4. Definir critérios de aceitação para cenários de sucesso e de erro, incluindo os códigos HTTP aprovados.
5. Documentar os requisitos de entrega: situação fictícia, Diagrama de Caso de Uso, especificação da API, prints do Postman e link do repositório.
6. Definir o comportamento padrão do campo `estoque` no POST de Produto: somente o envio explícito de `true` cadastra o produto como disponível; campo omitido ou `false` resulta em `false`.

### Princípios de especificação

- Cada item deve indicar se vem do manual [M], se é derivado [D], se é decisão aprovada do projeto [P] ou se ainda é proposta [PROP].
- O manual torna o PUT opcional; por decisão do projeto, será implementado somente `PUT /produtos/{id}` para atualizar os dados do produto, inclusive o indicador Boolean `estoque`. Não haverá PUT para Cliente ou Pedido.
- No POST de Produto, `estoque` será `false` por padrão; somente o Boolean `true` explicitamente enviado cadastra o produto como disponível.
- Não serão criados requisitos de desempenho, disponibilidade ou segurança que o manual não estabeleça.
- Não serão adicionados Seed, Flyway, Liquibase ou scripts de migração versionada.

### Entregável

Especificação de Requisitos com RF, RNF/restrições técnicas, regras de negócio, requisitos de entrega, critérios de aceitação, rastreabilidade e pontos de aprovação.

### Fontes de consulta no manual

- PDF, p. 1–2: cenário Baozi Store, objetivo, pedido e DER.
- PDF, p. 2–3: entidades, atributos e endpoints obrigatórios; PUT opcional.
- PDF, p. 3–5: testes Postman e conteúdo do PDF.
- PDF, p. 5: requisitos técnicos e arquitetura mínima.
- PDF, p. 6: critérios de avaliação e alerta de requisitos técnicos obrigatórios.

### Critério para concluir a fase

Critério atendido em 13/12/2026: os requisitos obrigatórios estão identificados, rastreados e verificáveis; as regras complementares estão separadas das exigências do manual; e as decisões necessárias para a especificação foram aprovadas. Detalhes do contrato JSON e da configuração técnica ficam para a Fase 3.

---

## Fase 3 — Planejamento da solução

**Status:** Concluída em 13/12/2026. As decisões técnicas, os contratos REST/JSON, a estratégia de testes e os ADRs necessários foram discutidos e aprovados.

**Objetivo:** definir a organização técnica da API antes da implementação.

**Diretriz de escopo:** cumprir integralmente os requisitos acadêmicos com uma API pequena, organizada e testável. Não ampliar o trabalho para ERP, autenticação, pagamentos, faturamento, interface gráfica, controle quantitativo de estoque, relatórios gerenciais, microsserviços ou infraestrutura de nuvem.

### Decisões técnicas aprovadas

| Item | Decisão |
|---|---|
| Linguagem e framework | Java 21 LTS + Spring Boot 4.2.0. |
| Build | Maven com Maven Wrapper. |
| Dependências | `spring-boot-starter-webmvc`, `spring-boot-starter-data-jpa`, `spring-boot-starter-validation` e H2 (`runtime`). |
| Banco | H2 em memória; inicia vazio a cada execução. |
| Arquitetura | MVC com `model`, `repository`, `controller`; camadas enxutas `service`, `dto` e `exception`. |
| Relacionamentos | `Pedido` terá dois `@ManyToOne` para Cliente e Produto, com LAZY e chaves estrangeiras obrigatórias. |
| Modelo | `Pedido` terá `id`, `cliente`, `produto`, `quantidade` e `valorTotal`; este último é complemento aprovado e documentado no ADR-005. |
| Contrato REST | CRUD para Cliente, Produto e Pedido; PUT integral somente para Produto. |
| Contrato de Pedido | POST recebe `clienteId`, `produtoId` e `quantidade`; resposta inclui `valorTotal` calculado e persistido pelo servidor. |
| Validação | Jakarta Bean Validation nos DTOs e regras dependentes do banco nas Services. |
| Erros | `@RestControllerAdvice` e JSON com `timestamp`, `status`, `error`, `message` e `path`; `details` quando necessário. |
| Diagnóstico | Log interno da exceção completa em falhas inesperadas; nunca expor stack trace ao consumidor. |
| H2/JPA | `jdbc:h2:mem:baozistore;DB_CLOSE_ON_EXIT=FALSE` e `spring.jpa.hibernate.ddl-auto=create-drop`; sem Seed ou migrações. |
| Testes | Postman como instrumento principal e obrigatório; sem suíte automatizada extensa. |
| ADRs | ADR-001 a ADR-004 registrados de forma resumida na seção 12 da Fase 3; ADR-005 registrado em documento individual. |

### Rotas aprovadas

| Recurso | Método | Caminho | Operação |
|---|---|---|---|
| Cliente | POST | `/clientes` | Criar |
| Cliente | GET | `/clientes` | Listar |
| Cliente | GET | `/clientes/{id}` | Consultar por ID |
| Cliente | DELETE | `/clientes/{id}` | Excluir |
| Produto | POST | `/produtos` | Criar |
| Produto | GET | `/produtos` | Listar |
| Produto | GET | `/produtos/{id}` | Consultar por ID |
| Produto | DELETE | `/produtos/{id}` | Excluir |
| Produto | PUT | `/produtos/{id}` | Atualizar `nome`, `preco` e `estoque` |
| Pedido | POST | `/pedidos` | Criar |
| Pedido | GET | `/pedidos` | Listar |
| Pedido | GET | `/pedidos/{id}` | Consultar por ID |
| Pedido | DELETE | `/pedidos/{id}` | Excluir |

### Regra complementar do valor total

O manual define que o pedido contém cliente, produto e quantidade, sem exigir expressamente `valorTotal`. O projeto aprovou acrescentar `Pedido.valorTotal` como `BigDecimal`: a API calcula `preço do produto no momento da criação × quantidade`, persiste o resultado e não o recalcula quando o preço atual do produto mudar. O consumidor não envia o total no POST. Ver [ADR-005 — Valor total do pedido](ADRs/ADR-005_Valor_Total_do_Pedido.md).

### Estratégia de testes e implementação

A implementação será incremental: projeto e banco; Cliente; Produto; Pedido e relacionamentos; regras de negócio; erros; revisão e README. O Postman será utilizado para validar as operações e produzir as capturas exigidas. Um teste complementar verificará que a alteração posterior do preço do produto não modifica o `valorTotal` de pedido já criado. Testes JUnit pontuais só serão adicionados se trouxerem benefício sem aumentar o escopo.

### Entregáveis e registros

- [Fase 3 — Planejamento da Solução](Fases/Fase_3_Planejamento_da_Solucao_Baozi_Store.md)
- [Consolidação das decisões da Fase 3](Atualizacao_Plano_de_Trabalho_Fase_3.md)
- [ADR-005 — Valor total do pedido](ADRs/ADR-005_Valor_Total_do_Pedido.md)

### Fontes técnicas adicionais

- Spring Boot 4.2.0 estável e anunciado em 19/11/2026: https://spring.io/blog/2026/11/19/spring-boot-4-2-0-available-now/.
- Requisitos de Java e Maven: https://docs.spring.io/spring-boot/system-requirements.html.
- Starter Spring MVC: https://docs.spring.io/spring-boot/reference/using/build-systems.html.
- H2 em memória e `create-drop`: https://docs.spring.io/spring-boot/reference/data/sql.html.

### Critério para concluir a fase

Atendido em 13/12/2026: stack, arquitetura, entidades, associações JPA, rotas, contratos JSON, validações, tratamento de erros, configuração H2, testes, sequência de implementação e ADRs foram definidos e aprovados. A Fase 3 está concluída.

---

## Fase 4 — Modelagem e diagramas

**Status:** Concluída em 13/12/2026. Os três diagramas foram elaborados, revisados e aprovados, e a consistência entre eles foi conferida.

**Objetivo:** representar visualmente as funcionalidades e o modelo de domínio da Baozi Store antes da implementação.

### 4.1. Diagrama de Caso de Uso UML — obrigatório [M]

**Status:** Concluído e aprovado.

O diagrama apresenta:

- ator principal **Usuário da API**, conforme a terminologia expressamente indicada pela professora;
- limite do sistema identificado como `Baozi Store API`;
- 13 casos de uso distribuídos entre Cliente, Produto e Pedido;
- operações de cadastro, consulta por ID, listagem e exclusão para as três entidades;
- atualização de Produto, operação PUT opcional adotada por decisão do projeto.

O Cliente não foi incluído como ator porque, no escopo aprovado, é uma entidade cujos dados são administrados pelo Usuário da API; não há interação direta do cliente final com a API.

**Arquivo:** `Diagramas/Casos de Uso.png`.

**Rastreabilidade:** PDF da professora, p. 4, seção “2. Diagrama caso de uso”. A identificação do ator como “Usuário da API” é mantida conforme o enunciado.

### 4.2. Diagrama Entidade-Relacionamento (DER) — modelo do projeto [P]

**Status:** Concluído e aprovado.

O DER foi elaborado a partir do modelo simplificado fornecido pela professora e preserva as três entidades e os tipos Java indicados no material. Foram identificadas as chaves primárias (PK), as chaves estrangeiras (FK) e as cardinalidades.

- `CLIENTE`: `id : Long` (PK), `nome : String`, `clienteDesde : LocalDate`.
- `PRODUTO`: `id : Long` (PK), `nome : String`, `preco : BigDecimal`, `estoque : Boolean`.
- `PEDIDO`: `id : Long` (PK), `clienteId : Long` (FK), `produtoId : Long` (FK), `quantidade : Integer` e `valorTotal : BigDecimal`.
- Um Cliente pode estar associado a zero ou muitos Pedidos; cada Pedido referencia exatamente um Cliente.
- Um Produto pode estar associado a zero ou muitos Pedidos; cada Pedido referencia exatamente um Produto.

`valorTotal` é uma extensão aprovada pelo projeto, não um atributo exigido expressamente pelo manual. O valor é calculado pela API na criação do pedido e persistido para preservar o valor histórico, conforme ADR-005.

O atributo `estoque` representa disponibilidade para venda (`true` = disponível; `false` = indisponível), não quantidade física.

**Arquivo:** `Diagramas/DER.png`.

**Rastreabilidade:** PDF da professora, p. 2, figura “DER (Diagrama Entidade Relacionamento) simplificado”, e p. 2–3, atributos sugeridos.

### 4.3. Diagrama de Classes UML — complementar [P]

**Status:** Concluído e aprovado como artefato complementar de engenharia. Não é uma entrega expressamente exigida pelo manual.

O diagrama representa somente as três classes de domínio, com atributos privados e tipos Java:

- `Cliente`: `id : Long`, `nome : String`, `clienteDesde : LocalDate`.
- `Produto`: `id : Long`, `nome : String`, `preco : BigDecimal`, `estoque : Boolean`.
- `Pedido`: `id : Long`, `quantidade : Integer`, `valorTotal : BigDecimal`, além das associações `cliente : Cliente` e `produto : Produto`.

As associações são navegáveis a partir de `Pedido`, refletindo a decisão JPA de utilizar dois relacionamentos `@ManyToOne`. As multiplicidades permanecem consistentes com o DER: muitos Pedidos para um Cliente e muitos Pedidos para um Produto. Não foram incluídos Controllers, Services, Repositories ou DTOs, pois o propósito é representar o modelo de domínio, não toda a arquitetura da aplicação.

**Arquivo:** `Diagramas/Classes.png`.

### 4.4. Revisão de consistência

A revisão confirmou que:

- os três diagramas representam as mesmas entidades e os mesmos relacionamentos;
- os tipos utilizados correspondem aos tipos Java indicados no material da professora;
- o DER representa as FKs `clienteId` e `produtoId`, enquanto o Diagrama de Classes representa essas referências como associações Java;
- as cardinalidades são coerentes entre DER e Diagrama de Classes;
- `valorTotal` aparece como extensão de projeto, conforme ADR-005, sem ser atribuído ao enunciado da professora;
- os 13 casos de uso correspondem às rotas aprovadas na Fase 3;
- o ator do Diagrama de Caso de Uso permanece “Usuário da API”, conforme solicitado no manual.

### Entregáveis da Fase 4

- `Diagramas/Casos de Uso.png` — diagrama obrigatório;
- `Diagramas/DER.png` — modelo entidade-relacionamento revisado;
- `Diagramas/Classes.png` — diagrama de classes complementar.

Os códigos PlantUML utilizados para gerar os diagramas foram construídos durante a fase e podem ser mantidos junto aos artefatos do projeto para facilitar alterações futuras.

### Critério de conclusão

Atendido em 13/12/2026: o Diagrama de Caso de Uso obrigatório está concluído e coerente com os requisitos; o DER e o Diagrama de Classes estão concluídos e consistentes entre si e com as decisões aprovadas na Fase 3. A Fase 4 está encerrada; a próxima etapa é a Fase 5 — Implementação.

---

## Fase 5 — Implementação da API

**Objetivo:** construir a API REST com as tecnologias e a arquitetura mínima exigidas.

### Sequência sugerida

1. Criar o projeto Spring Boot com as dependências necessárias.
2. Configurar a conexão com o banco relacional escolhido e a criação simples das tabelas necessária à execução.
3. Criar as entidades `Cliente`, `Produto` e `Pedido`.
4. Mapear os atributos e os relacionamentos com JPA.
5. Criar os repositórios com Spring Data JPA.
6. Criar os controllers e os endpoints de Cliente.
7. Executar e verificar as operações de Cliente.
8. Repetir a implementação e a verificação para Produto, incluindo `PUT /produtos/{id}` para atualizar os dados e o indicador `estoque`.
9. Implementar Pedido, incluindo as associações com cliente e produto e o cálculo/persistência de `valorTotal` definido no ADR-005.
10. Implementar as validações e regras de negócio aprovadas na Fase 2 e na Fase 3.
11. Verificar respostas JSON e tratamento dos casos de erro.
12. Atualizar o repositório GitHub com o código-fonte.

### Cuidados de implementação

- Preservar as tecnologias obrigatórias: Java, Spring Boot, Spring Data JPA e banco relacional.
- Utilizar JSON nos endpoints.
- Manter os pacotes mínimos `model`, `repository` e `controller`.
- Garantir que Pedido contenha a referência ao cliente, ao produto, à quantidade e o `valorTotal` complementar calculado pelo servidor.
- Não implementar funcionalidades fora do escopo antes de concluir os requisitos obrigatórios.
- Manter a implementação coerente com os requisitos e diagramas aprovados.

### Entregável

Projeto Spring Boot executável, com entidades, persistência e endpoints obrigatórios implementados.

### Fontes de consulta no manual

- PDF, p. 1–3: objetivo, cenário, entidades e operações necessárias.
- PDF, p. 5: requisitos técnicos e arquitetura mínima.

### Critério para concluir a fase

A aplicação deverá iniciar, conectar-se ao banco e permitir executar as operações obrigatórias de cada entidade. A confirmação final será feita por meio dos testes da fase seguinte.

---

## Fase 6 — Testes e validação com Postman

**Objetivo:** verificar o funcionamento da API e produzir as capturas exigidas para o relatório.

### 6.1. Testes funcionais obrigatórios

O manual exige evidências de criação, listagem geral e consulta por ID. Na seção de conteúdo do PDF, também exige prints de DELETE. Para cobrir todos os pontos do manual, vamos registrar evidências de todas essas operações para as três entidades.

| Entidade | Criar (POST) | Listar (GET geral) | Consultar por ID (GET) | Excluir (DELETE) |
|---|---:|---:|---:|---:|
| Cliente | Obrigatório | Obrigatório | Obrigatório | Obrigatório |
| Produto | Obrigatório | Obrigatório | Obrigatório | Obrigatório |
| Pedido | Obrigatório | Obrigatório | Obrigatório | Obrigatório |

### 6.2. Testes de regras e situações inválidas

Além das capturas obrigatórias, executar testes para as regras de negócio que forem aprovadas na Fase 2. Exemplos de cenários a considerar:

- criar pedido com cliente e produto existentes;
- tentar criar pedido com cliente inexistente;
- tentar criar pedido com produto inexistente;
- tentar registrar quantidade igual a zero ou negativa;
- consultar ID inexistente;
- excluir ID inexistente;
- avaliar a exclusão de cliente ou produto já referenciado por pedido;
- verificar que um produto com `estoque = false` não permite a criação de novo pedido;
- verificar que cliente ou produto associado a pedido não pode ser excluído;
- verificar que `valorTotal` é calculado no momento da criação e permanece inalterado quando o preço atual do produto muda, conforme ADR-005.

Esses casos complementares são propostas de validação; não são todos explicitamente exigidos pelo manual. Serão ajustados conforme as regras aprovadas.

### 6.3. Organização das evidências

- Criar uma coleção no Postman com as requisições organizadas por entidade.
- Utilizar os dados do cenário fictício definido para o trabalho.
- Garantir que o nome do cliente nos testes esteja no formato exigido pela professora: nome do aluno seguido do RU.
- Capturar as respostas relevantes, de forma que método, endpoint, corpo enviado e resultado fiquem legíveis.
- Manter os dados dos prints coerentes com a descrição da situação fictícia.
- Guardar os arquivos de imagem em uma pasta de evidências para inserir no relatório.

### Entregável

Coleção organizada no Postman, registro dos resultados dos testes e capturas de tela legíveis para o PDF.

### Fontes de consulta no manual

- PDF, p. 3: “Testes com Postman (OBRIGATÓRIO)” — criar Cliente, Produto e Pedido; listagem geral; consulta por ID; aviso de que sem prints o trabalho não será considerado completo.
- PDF, p. 4–5: descrição fictícia e exigência de que as informações descritas estejam presentes nos prints; lista de evidências que inclui POST, GET geral, GET por ID e DELETE.

### Critério para concluir a fase

Todas as operações obrigatórias devem ter sido executadas e documentadas. Os prints precisam ser legíveis e usar dados consistentes com a situação fictícia apresentada no relatório.

---

## Fase 7 — Documentação e entrega

**Objetivo:** montar o PDF final no modelo fornecido e conferir todos os critérios de avaliação.

### 7.1. Estrutura do documento final

A estrutura abaixo segue os cinco itens do modelo DOCX e do manual da professora.

| Ordem | Seção do PDF final | Conteúdo | Fonte de consulta |
|---:|---|---|---|
| — | Capa | Instituição, escola, curso, disciplina/título, nome e RU, cidade e ano. | `ATIVIDADE PRATICA - MODELO.docx`, p. 1. |
| 1 | Descrição de uma situação fictícia | Contexto da Baozi Store, cliente com nome+RU, produto e pedido com quantidade. | Manual, p. 4, item 1; modelo DOCX, p. 2. |
| 2 | Diagrama de Caso de Uso | Ator Usuário da API e casos de uso das operações de Cliente, Produto e Pedido. | Manual, p. 4, item 2; modelo DOCX, p. 2. |
| 3 | Especificação da API desenvolvida | Entidades, campos e endpoints implementados. | Manual, p. 4–5, item 3; modelo DOCX, p. 2. |
| 4 | Prints do Postman | Evidências de POST, GET geral, GET por ID e DELETE, com dados coerentes com a situação fictícia. | Manual, p. 3 e p. 5, itens de testes e conteúdo do PDF; modelo DOCX, p. 2. |
| 5 | Link do repositório | Endereço do GitHub ou similar contendo o código-fonte. | Manual, p. 5, item 5; modelo DOCX, p. 2. |

### 7.2. Conferência de avaliação

| Critério da professora | Pontos | Evidência/ação para atender |
|---|---:|---|
| Entidades criadas corretamente | 2,0 | Conferir atributos, tipos e persistência de Cliente, Produto e Pedido. |
| Endpoints funcionando | 2,0 | Executar e conferir todos os endpoints obrigatórios. |
| Banco configurado corretamente | 1,0 | Demonstrar que a aplicação persiste e recupera os dados no banco relacional. |
| Testes no Postman com prints | 2,0 | Incluir capturas legíveis dos testes exigidos. |
| Documento PDF bem organizado | 1,0 | Seguir a estrutura do modelo DOCX e revisar formatação. |
| Clareza do estudo de caso | 1,0 | Apresentar uma situação fictícia clara e coerente com os dados usados nos testes. |
| Diagrama Caso de Uso | 1,0 | Incluir diagrama UML com o ator e os casos de uso solicitados. |
| **Total** | **10,0** | **Todos os critérios devem ser conferidos.** |

**Alerta do manual:** o trabalho sem os requisitos técnicos obrigatórios será zerado. Por isso, a conformidade técnica deve ser verificada desde a configuração do projeto, e não apenas na revisão final.

**Fonte:** PDF, p. 6, “Critérios de Avaliação”.

### 7.3. Checklist final de entrega

- [ ] Capa preenchida corretamente com os dados do aluno.
- [ ] Situação fictícia da Baozi Store descrita.
- [ ] Cliente identificado com nome seguido do RU.
- [ ] Produto e pedido descritos na situação fictícia.
- [ ] Diagrama de Caso de Uso incluído.
- [ ] Entidades e campos documentados.
- [ ] Endpoints implementados documentados.
- [ ] Prints de POST para Cliente, Produto e Pedido.
- [ ] Prints de GET geral para as três entidades.
- [ ] Prints de GET por ID para as três entidades.
- [ ] Prints de DELETE para as três entidades.
- [ ] Dados do relatório coerentes com os dados dos prints.
- [ ] Link do repositório acessível e contendo o código-fonte.
- [ ] Projeto utiliza Java, Spring Boot, Spring Data JPA e banco relacional.
- [ ] JSON utilizado nos endpoints.
- [ ] Pacotes `model`, `repository` e `controller` presentes.
- [ ] PDF revisado e salvo no formato solicitado.

---

## 5. Matriz de rastreabilidade: manual → trabalho

Esta matriz permite localizar rapidamente a origem de cada exigência e verificar onde ela será atendida.

| Exigência do manual | Local no PDF | Fase deste plano | Evidência final |
|---|---:|---|---|
| Construir API REST para a Baozi Store | p. 1 | Fases 1, 3 e 5 | Projeto implementado e especificação da API |
| Exercitar entidades JPA e banco relacional | p. 1 | Fases 2, 3 e 5 | Código das entidades e configuração do banco |
| Implementar endpoints CRUD básicos | p. 1 e p. 3 | Fases 2, 3 e 5 | Endpoints funcionais |
| Cadastrar clientes, produtos e pedidos | p. 1 | Fases 1, 2 e 5 | Operações da API e prints |
| Pedido com cliente, produto e quantidade | p. 2 | Fases 1, 2, 4 e 5 | Modelo, regra e teste de pedido |
| Entidades e atributos sugeridos | p. 2–3 | Fases 2, 3, 4 e 5 | Classes e persistência |
| POST, GET por ID, GET geral e DELETE | p. 3 | Fases 2, 3, 5 e 6 | Endpoints e evidências no Postman |
| PUT opcional | p. 3 | Fases 2, 3, 4, 5 e 6 | PUT de Produto implementado por decisão do projeto; refletir no caso de uso, API e testes |
| Prints de criação, listagem e consulta | p. 3 | Fase 6 | Capturas no PDF |
| Situação fictícia com cliente nome+RU, produto e pedido | p. 4 | Fases 1, 2 e 7 | Seção 1 do PDF |
| Diagrama de Caso de Uso UML com Usuário da API | p. 4 | Fase 4 | Seção 2 do PDF |
| Especificação das entidades, campos e endpoints | p. 4–5 | Fases 2, 3, 5 e 7 | Seção 3 do PDF |
| Prints de POST, GET geral, GET por ID e DELETE | p. 5 | Fase 6 | Seção 4 do PDF |
| Link para repositório com código-fonte | p. 5 | Fases 3, 5 e 7 | Seção 5 do PDF |
| Java, Spring Boot, Spring Data JPA, banco relacional, JSON e MVC | p. 5 | Fases 2, 3 e 5 | Projeto e especificação técnica |
| Pacotes model, repository e controller | p. 5 | Fases 3 e 5 | Estrutura do código |
| Critérios de avaliação e alerta de zeramento | p. 6 | Todas, com revisão na Fase 7 | Checklist de conformidade |

---

## 6. Registro de decisões e pontos a resolver nas próximas fases

### 6.1. Decisões da Fase 1 — aprovadas em 13/12/2026

| ID | Decisão aprovada | Consequência para o projeto |
|---|---|---|
| DEC01 | O único campo `estoque` (Boolean) representa a disponibilidade do produto para venda. `true` = disponível; `false` = indisponível. | Não criar campo adicional `comercializavel` nem controlar quantidade física de unidades. |
| DEC02 | A quantidade do pedido deve ser um inteiro positivo. | Rejeitar zero, valores negativos e valores que não sejam inteiros. |
| DEC03 | Não permitir pedido de produto indisponível (`estoque = false`). | Validar a disponibilidade do produto ao registrar pedido. |
| DEC04 | Impedir exclusão de Cliente ou Produto que possua pedidos associados. | Preservar integridade referencial; tratar a tentativa como conflito HTTP 409. |
| DEC05 | `clienteDesde` será preenchido automaticamente no cadastro. | O consumidor da API não precisa enviar esse campo no POST de cliente. |
| DEC06 | A API permitirá cadastrar produtos desde o início, sem limitar o número de produtos cadastráveis. | O cenário inicial e a situação fictícia usarão um Baozi, mas o cadastro não será fixado nem pré-carregado. |
| DEC07 | O banco inicia sem dados de negócio; não haverá Seed nem ferramenta/script de migração versionada. | Cliente, Produto e Pedido serão cadastrados manualmente via API/Postman. A estrutura/tabelas serão inicializadas de forma simples com a configuração JPA/Hibernate escolhida. |
| DEC08 | A API adotará uma convenção coerente de códigos HTTP: 200, 201, 204, 400, 404 e 409, conforme o cenário. | A convenção será documentada na especificação da API; não é uma tabela imposta pelo manual da professora. |
| DEC09 | ADRs serão usados de forma enxuta, apenas para decisões arquiteturais relevantes. | Regras de negócio permanecem na especificação de requisitos; não criar ADR para cada detalhe. |
| DEC10 | Implementar `PUT /produtos/{id}` como operação opcional adotada pelo projeto para atualizar dados do produto, inclusive `estoque`. | Permite cadastrar produtos no catálogo sem disponibilidade e alterar posteriormente o indicador Boolean; não cria controle quantitativo de estoque. |
| DEC11 | No POST de Produto, somente o envio explícito de `estoque = true` cadastra o produto como disponível; se o campo for omitido ou enviado como `false`, o valor persistido será `false`. | Produto começa indisponível por padrão, salvo declaração explícita de disponibilidade. Valores de tipo incompatível com Boolean devem ser rejeitados. |

### 6.2. Convenção HTTP aprovada — detalhamento inicial

| Código | Uso previsto |
|---|---|
| 200 OK | Consulta/listagem concluída com resposta. |
| 201 Created | Recurso criado com sucesso. |
| 204 No Content | Exclusão concluída sem corpo de resposta. |
| 400 Bad Request | Requisição inválida ou dados que não passam nas validações, como quantidade zero ou negativa. |
| 404 Not Found | Recurso solicitado ou referência de cliente/produto não encontrada. |
| 409 Conflict | Operação incompatível com o estado atual, como pedido de produto indisponível ou tentativa de excluir cliente/produto associado a pedidos. |

Os códigos acima são uma convenção de projeto aprovada. Os códigos e as mensagens definitivas serão registrados nos contratos dos endpoints durante a Fase 2/3.

### 6.3. Decisões que pertencem às fases seguintes

| Decisão/atividade | Situação | Fase prevista |
|---|---|---|
| Modelar os diagramas com base na solução técnica aprovada | Concluído em 13/12/2026: Caso de Uso, DER e Diagrama de Classes elaborados, aprovados e revisados quanto à consistência. | Fase 4 — Modelagem e diagramas |
| Implementar a API e configurar o projeto conforme a Fase 3 | Concluída em 14/12/2026. | Fase 5 — Implementação |
| Executar testes no Postman e produzir capturas obrigatórias | Estratégia definida; execução ainda não iniciada. | Fase 6 — Testes e validação |
| Montar o PDF final e entregar o repositório | Estrutura de entrega já identificada no manual; execução futura. | Fase 7 — Documentação e entrega |

## 7. Consolidação das decisões discutidas em 13/12/2026

As decisões DEC01 a DEC09 foram apresentadas, discutidas e aprovadas pelo aluno. Com isso, as ambiguidades centrais da análise foram resolvidas e a Fase 1 pode ser considerada concluída.

### 7.1. Inicialização do banco

- O manual exige banco relacional, mas não exige Seed, Flyway, Liquibase ou scripts de migração versionada.
- O projeto iniciará sem registros de negócio pré-carregados.
- Cliente, Produto e Pedido serão cadastrados manualmente por requisições da API, reproduzindo o cenário de teste solicitado.
- As tabelas serão inicializadas de forma simples com a configuração JPA/Hibernate adequada ao banco escolhido.
- A professora não dependerá dos dados existentes no localhost do aluno; as instruções de execução do repositório deverão permitir iniciar a aplicação em outro ambiente.

### 7.2. Limite entre exigência acadêmica e decisão do projeto

O manual define o modelo básico, as entidades, os endpoints, as tecnologias, o diagrama de caso de uso, as evidências no Postman e os itens do PDF. As regras complementares e a convenção HTTP registradas neste plano são decisões de projeto aprovadas para dar consistência à API. Elas não devem ser descritas como exigências textuais da professora.

### 7.3. Próximo passo

As Fases 1, 2, 3 e 4 foram concluídas em 13/12/2026. A Fase 2 está registrada em [Fase 2 — Engenharia de Requisitos: Baozi Store](Fases/Fase_2_Engenharia_de_Requisitos_Baozi_Store.md), e a Fase 3 em [Fase 3 — Planejamento da Solução](Fases/Fase_3_Planejamento_da_Solucao_Baozi_Store.md). As decisões técnicas aprovadas incluem Java 21, Spring Boot 4.2.0, Maven, H2 em memória, arquitetura enxuta, associações JPA, contratos JSON, validações, tratamento de erros, estratégia de testes e ADRs. O atributo complementar `Pedido.valorTotal` foi formalizado no [ADR-005](ADRs/ADR-005_Valor_Total_do_Pedido.md). Na Fase 4, foram concluídos o Diagrama de Caso de Uso obrigatório, o DER revisado e o Diagrama de Classes complementar. A próxima etapa é a Fase 5 — Implementação da API.

## 8. Registro de progresso

Atualizar esta seção ao concluir cada fase.

| Fase | Status | Data de conclusão | Observações |
|---|---|---|---|
| 1 — Análise do estudo de caso | Concluída | 13/12/2026 | Ambiguidades centrais resolvidas; DEC01–DEC09 aprovadas e registradas. |
| 2 — Engenharia de requisitos | Concluída | 13/12/2026 | Requisitos, regras e critérios aprovados; DEC11 define `estoque = false` por padrão, salvo envio explícito de `true`. Detalhamento técnico foi concluído na Fase 3. |
| 3 — Planejamento da solução | Concluída | 13/12/2026 | Stack, arquitetura, JPA, contratos REST/JSON, validações, logs, testes e ADRs aprovados; ADR-005 registra `Pedido.valorTotal`. |
| 4 — Modelagem e diagramas | Concluída | 13/12/2026 | Diagrama de Caso de Uso, DER e Diagrama de Classes aprovados; consistência entre os modelos revisada. |
| 5 — Implementação | Concluída | 14/12/2026 | API implementada com as 13 rotas e as regras aprovadas; README com instruções de execução. |
| 6 — Testes e validação | Não iniciada | — | — |
| 7 — Documentação e entrega | Não iniciada | — | — |

## 9. Regra de condução do trabalho

- O PDF da professora é a referência principal para decidir o que é obrigatório.
- O DOCX é a referência de formatação e organização do documento final.
- Toda decisão que não estiver expressa no manual deverá ser identificada como decisão ou proposta do projeto.
- Antes de avançar de fase, conferir o critério de conclusão da fase atual.
- Manter requisitos, diagramas, código, testes e relatório coerentes entre si.
- Priorizar os requisitos obrigatórios da atividade. Funcionalidades extras só serão consideradas depois que o escopo obrigatório estiver concluído.

---

## 10. Referências

1. **KANASHIRO, Luciane.** *Trabalho de Desenvolvimento Web Back End — API REST Baozi Store*. Material da atividade prática da disciplina Desenvolvimento Web Back-End, UNINTER. Arquivo fornecido pelo aluno: `TRABALHO DE DESENVOLVIMENTO WEB BACK_2026.pdf`, 6 páginas.
2. **UNINTER.** *Atividade Prática — Modelo*. Arquivo fornecido pelo aluno: `ATIVIDADE PRATICA - MODELO.docx`, 2 páginas.
