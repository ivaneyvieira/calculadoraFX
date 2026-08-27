# UI Contract: Calculator

**Date**: 2026-08-26
**Type**: JavaFX UI Contract

## Botões da Interface

| Botão | Tipo | Descrição | Comportamento |
|-------|------|-----------|---------------|
| 0-9 | Número | Dígito 0-9 | Adiciona dígito ao número atual |
| . | Decimal | Ponto decimal | Adiciona ponto (trata ".5" como "0.5") |
| + | Operador | Soma | Seleciona operação ADD |
| - | Operador | Subtração | Seleciona operação SUBTRACT |
| × | Operador | Multiplicação | Seleciona operação MULTIPLY |
| ÷ | Operador | Divisão | Seleciona operação DIVIDE |
| = | Ação | Calcular | Executa cálculo e exibe resultado |
| C | Ação | Limpar | Reseta display para "0" |

## Display

| Área | Conteúdo | Formato |
|------|----------|---------|
| Display Principal | Equação completa | `{a} {op} {b} = {resultado}` |
| Display Resultado | Apenas o resultado | `{resultado}` ou `{erro}` |

## Estados da UI

### Estado: Idle
- Display mostra: "0"
- Botões ativos: números, decimal

### Estado: Digitando Primeiro Número
- Display mostra: dígitos sendo digitados
- Botões ativos: números, decimal, operadores, igual

### Estado: Operador Selecionado
- Display mostra: `{primeiro número} {operador}`
- Botões ativos: números, decimal

### Estado: Digitando Segundo Número
- Display mostra: `{a} {op} {b}`
- Botões ativos: números, decimal, igual

### Estado: Resultado
- Display mostra: `{a} {op} {b} = {resultado}`
- Botões ativos: números (inicia novo cálculo), C

### Estado: Erro
- Display mostra: mensagem de erro
- Botões ativos: números (limpa erro e inicia), C

## Validação de Entrada

| Entrada | Validação | Resultado |
|---------|-----------|-----------|
| Número decimal sem zero à esquerda (ex: ".5") | Auto-correção | Tratado como "0.5" |
| Mais de um ponto decimal | Rejeição | Ignora segundo ponto |
| Divisão por zero | Erro | "Cannot divide by zero" |
| Igual sem números | Ignorado | Display permanece "0" |

## Exemplos de Interação

### Soma Básica
1. Usuário clica: 5, +, 3, =
2. Display: "5 + 3 = 8"

### Divisão por Zero
1. Usuário clica: 8, ÷, 0, =
2. Display: "Cannot divide by zero"

### Decimal
1. Usuário clica: ., 5, +, ., 5, =
2. Display: "0.5 + 0.5 = 1"

### Limpar
1. Usuário clica: 5, +, 3
2. Usuário clica: C
3. Display: "0"
