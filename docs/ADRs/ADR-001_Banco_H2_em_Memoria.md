# ADR-001 — Banco H2 em memória, sem seed ou migrações

**Projeto:** API REST Baozi Store  
**Status:** Aprovado  
**Data da decisão:** 13/12/2026  
**Fase:** 3 — Planejamento da Solução  
**Classificação:** Decisão do projeto [P].  
**Registro:** documento individual criado em 14/12/2026.

---

## 1. Contexto

O manual exige um banco relacional e aceita MySQL, MariaDB ou H2. O projeto é acadêmico e precisa ser executado com facilidade em outra máquina.

## 2. Decisão

Usar H2 em memória (`jdbc:h2:mem:baozistore;DB_CLOSE_ON_EXIT=FALSE`), com as tabelas criadas pelo Hibernate (`ddl-auto=create-drop`). O banco inicia sem dados de negócio, sem seed, Flyway ou Liquibase.

## 3. Alternativas consideradas

| Alternativa | Avaliação |
|---|---|
| MySQL ou MariaDB | Mantêm os dados entre execuções, mas exigem instalar e configurar um servidor. |
| H2 em memória | Não exige instalação e reproduz sempre o mesmo estado inicial. **Alternativa escolhida.** |

## 4. Consequências

### Positivas

- Quem avaliar o projeto não precisa instalar um banco.
- Cada execução começa do zero, com IDs previsíveis.

### Limites e custos

- Os dados são perdidos ao encerrar a aplicação.
- Os prints do Postman devem ser feitos numa única execução.

## 5. Rastreabilidade

- **Manual:** p. 5 — banco relacional (MySQL, MariaDB ou H2).
- **Projeto:** DEC07.
