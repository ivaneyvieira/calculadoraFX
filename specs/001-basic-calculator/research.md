# Research: Basic Calculator

**Date**: 2026-08-26
**Feature**: Basic Calculator

## Decisions

### 1. Framework UI

**Decision**: JavaFX 21 com FXML

**Rationale**: JavaFX é o framework desktop padrão para Java moderno. FXML permite separar layout (XML) da lógica (Java), facilitando manutenção e testes.

**Alternatives Considered**: 
- Swing (obsoleto, menos flexível)
- JavaFX puro (sem FXML - mais código, menos separação)

### 2. Arquitetura

**Decision**: Padrão MVC (Model-View-Controller)

**Rationale**: Alinha com Princípio III da constituição (Separation of Concerns). Model contém dados, View contém UI, Controller gerencia interações.

**Alternatives Considered**:
- MVP (sem necessidade de abstração adicional para este escopo)
- MVVM (JavaFX suporta, mas FXML+Controller é mais simples)

### 3. Sistema de Build

**Decision**: Maven (pom.xml)

**Rationale**: Padrão da indústria para Java, gerencia dependências automaticamente, suporta JavaFX via plugin.

**Alternatives Considered**:
- Gradle (alternativa válida, mas Maven é mais maduro)
- Sem build tool (invivável para projetos com dependências)

### 4. Testes

**Decision**: JUnit 5 + Mockito + TestFX

**Rationale**: JUnit 5 é o padrão para Java moderno. Mockito para mocks. TestFX para testes de UI JavaFX (integração).

**Alternatives Considered**:
- JUnit 4 (sem suporte a lambdas, menos expressivo)
- AssertJ (opcional, pode ser adicionado depois)

### 5. Tratamento de Decimais

**Decision**: `BigDecimal` com escala 10, modo `HALF_UP`

**Rationale**: `double` tem problemas de precisão (ex: 0.1 + 0.2 ≠ 0.3). `BigDecimal` fornece precisão exata para cálculos financeiros/educacionais.

**Alternatives Considered**:
- `double` com formatação (impreciso)
- Bibliotecas externas (overkill para este escopo)

### 6. Estrutura de Diretórios

**Decision**: Padrão Maven (`src/main/java`, `src/test/java`)

**Rationale**: Padrão amplamente reconhecido, ferramentas e IDEs esperam esta estrutura.

**Alternatives Considered**:
- Gradle (estrutura similar)
- Estrutura customizada (dificulta integração com ferramentas)

## Resumo

| Área | Decisão | Justificativa Principal |
|------|---------|------------------------|
| UI | JavaFX 21 + FXML | Padrão Java desktop, separação UI/lógica |
| Arquitetura | MVC | Conforme constituição, testável |
| Build | Maven | Padrão indústria, gerenciamento dependências |
| Testes | JUnit 5 + Mockito + TestFX | Cobertura completa (unit + UI) |
| Precisão | BigDecimal | Precisão exata para decimais |
| Estrutura | Maven layout | Padrão reconhecido por ferramentas |
