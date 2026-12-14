# Consolidação das decisões — Fase 3 | Baozi Store

**Data:** 13/12/2026  
**Status:** Fase 3 concluída; decisões técnicas e contratos principais aprovados.  
**Próxima fase:** Fase 4 — Modelagem e diagramas.

## Diretriz de escopo

A atividade será desenvolvida com qualidade e sem expansão desnecessária para um ERP. A arquitetura terá apenas as camadas e dependências justificadas pelo escopo acadêmico. O Postman será o principal instrumento de validação e evidência; não será criada uma suíte extensa de testes automatizados.

## Decisões aprovadas

| Item | Decisão final |
|---|---|
| Linguagem e framework | Java 21 LTS + Spring Boot 4.2.0. |
| Build | Maven com Maven Wrapper. |
| Dependências | `spring-boot-starter-webmvc`, `spring-boot-starter-data-jpa`, `spring-boot-starter-validation` e H2 em runtime. |
| Banco | H2 em memória, iniciado vazio a cada execução. |
| Arquitetura | MVC com `model`, `repository`, `controller`; camadas complementares enxutas `service`, `dto` e `exception`. |
| JPA | `Pedido` usa dois `@ManyToOne` para Cliente e Produto, com LAZY; sem relacionamentos inversos desnecessários ou cascata de exclusão. |
| Entidades | Atributos definidos; `Pedido` também terá `valorTotal: BigDecimal`, por decisão complementar registrada no ADR-005. |
| REST | Rotas `/clientes`, `/produtos` e `/pedidos`; CRUD mínimo e PUT integral somente de Produto. |
| JSON | POST de Pedido recebe `clienteId`, `produtoId` e `quantidade`; resposta acrescenta `valorTotal` calculado pelo servidor. |
| PUT Produto | `nome`, `preco` e `estoque` são campos obrigatórios no corpo. |
| Validações | Jakarta Bean Validation para formato/valor; Service para regras que dependem do banco. |
| Erros | `@RestControllerAdvice`, JSON com `timestamp`, `status`, `error`, `message` e `path`; `details` quando houver vários campos inválidos. |
| Logs | Falhas inesperadas registram stack trace no log do servidor; stack trace não é exposta ao consumidor. Sem chamadas de log indiscriminadas em todos os métodos. |
| H2/JPA | `jdbc:h2:mem:baozistore;DB_CLOSE_ON_EXIT=FALSE`, `ddl-auto=create-drop`, sem seed e sem migrações. |
| Testes | Postman como meio principal e obrigatório de evidência; testes automatizados apenas pontuais se não aumentarem o escopo. |
| ADRs | ADR-001 a ADR-004 registrados de forma resumida na seção 12 da Fase 3; ADR-005, em documento individual, documenta `valorTotal` como snapshot no momento da criação. |

## Esclarecimento sobre `valorTotal`

O manual da professora exige que Pedido identifique cliente, produto e quantidade, mas não exige expressamente o atributo `valorTotal`. O projeto decidiu acrescentá-lo como complemento simples: o servidor calcula `preço vigente × quantidade` no POST, persiste o resultado e retorna o campo nas respostas de Pedido. Uma alteração posterior no preço do Produto não modifica o total de pedidos anteriores.

Registro individual: [ADR-005 — Valor total do pedido como snapshot da criação](ADRs/ADR-005_Valor_Total_do_Pedido.md).

## Tratamento de erros e diagnóstico

O JSON retornado ao Postman informa o contexto da falha (data/hora, status, mensagem e endpoint). Em caso de erro inesperado, o log interno do servidor guarda a exceção completa para investigação. O retorno HTTP não expõe stack trace nem detalhes internos.

## Situação das fases

- Fase 1 — Análise do problema: concluída.
- Fase 2 — Engenharia de requisitos: concluída.
- Fase 3 — Planejamento da solução: concluída em 13/12/2026.
- Fase 4 — Modelagem e diagramas: próxima etapa.
- Fases 5 a 7 — Implementação, testes e entrega: ainda não iniciadas.

**Documento detalhado:** [Fase 3 — Planejamento da Solução](Fases/Fase_3_Planejamento_da_Solucao_Baozi_Store.md).  
**Plano central:** [Plano de Trabalho Baozi Store](Plano_de_Trabalho_Baozi_Store.md).
