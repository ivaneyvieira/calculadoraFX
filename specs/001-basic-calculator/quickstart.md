# Quickstart: Basic Calculator

**Date**: 2026-08-26
**Feature**: Basic Calculator

## Pré-requisitos

- Java 21 LTS instalado
- Maven 3.8+ instalado
- JavaFX SDK 21 (gerenciado automaticamente pelo Maven)

## Setup do Projeto

```bash
# 1. Clonar o repositório
git clone <repository-url>
cd <project-directory>

# 2. Instalar dependências
mvn clean install

# 3. Compilar o projeto
mvn compile
```

## Executar a Aplicação

```bash
# Executar via Maven
mvn javafx:run

# OU executar o JAR (após build)
mvn package
java --module-path /path/to/javafx-sdk --add-modules javafx.controls,javafx.fxml -jar target/calculator-1.0.0.jar
```

## Cenários de Validação

### Cenário 1: Soma Básica (P1)
**Objetivo**: Verificar que a soma funciona corretamente

1. Iniciar a aplicação
2. Clicar nos botões: `5`, `+`, `3`, `=`
3. **Esperado**: Display mostra "5 + 3 = 8"

### Cenário 2: Subtração (P1)
**Objetivo**: Verificar que a subtração funciona corretamente

1. Iniciar a aplicação
2. Clicar nos botões: `1`, `0`, `-`, `4`, `=`
3. **Esperado**: Display mostra "10 - 4 = 6"

### Cenário 3: Multiplicação (P1)
**Objetivo**: Verificar que a multiplicação funciona corretamente

1. Iniciar a aplicação
2. Clicar nos botões: `6`, `×`, `7`, `=`
3. **Esperado**: Display mostra "6 × 7 = 42"

### Cenário 4: Divisão (P1)
**Objetivo**: Verificar que a divisão funciona corretamente

1. Iniciar a aplicação
2. Clicar nos botões: `1`, `5`, `÷`, `3`, `=`
3. **Esperado**: Display mostra "15 ÷ 3 = 5"

### Cenário 5: Divisão por Zero (P2)
**Objetivo**: Verificar tratamento de erro

1. Iniciar a aplicação
2. Clicar nos botões: `8`, `÷`, `0`, `=`
3. **Esperado**: Display mostra "Cannot divide by zero"

### Cenário 6: Limpar (P3)
**Objetivo**: Verificar reset do calculador

1. Iniciar a aplicação
2. Clicar nos botões: `5`, `+`, `3`
3. Clicar no botão `C`
4. **Esperado**: Display mostra "0"

### Cenário 7: Decimal (P4)
**Objetivo**: Verificar suporte a números decimais

1. Iniciar a aplicação
2. Clicar nos botões: `3`, `.`, `5`, `+`, `2`, `.`, `5`, `=`
3. **Esperado**: Display mostra "3.5 + 2.5 = 6"

### Cenário 8: Decimal sem Zero (Edge Case)
**Objetivo**: Verificar auto-correção de ".5" para "0.5"

1. Iniciar a aplicação
2. Clicar nos botões: `.`, `5`, `+`, `.`, `5`, `=`
3. **Esperado**: Display mostra "0.5 + 0.5 = 1"

## Executar Testes

```bash
# Executar todos os testes
mvn test

# Executar testes específicos
mvn test -Dtest=CalculatorServiceTest
mvn test -Dtest=CalculationTest
mvn test -Dtest=OperatorTest

# Gerar relatório de cobertura
mvn jacoco:report
# Abrir target/site/jacoco/index.html
```

## Verificar Cobertura

```bash
# Meta: 100% cobertura nas operações de cálculo
mvn jacoco:check
```

## Comandos Úteis

| Comando | Descrição |
|---------|-----------|
| `mvn clean` | Limpa build anterior |
| `mvn compile` | Compila o código |
| `mvn test` | Executa testes unitários |
| `mvn package` | Gera JAR executável |
| `mvn javafx:run` | Executa a aplicação JavaFX |
| `mvn jacoco:report` | Gera relatório de cobertura |
