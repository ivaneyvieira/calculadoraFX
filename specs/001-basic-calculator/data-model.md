# Data Model: Basic Calculator

**Date**: 2026-08-26
**Feature**: Basic Calculator

## Entities

### Calculation

Representa uma única operação aritmética.

| Campo | Tipo | Descrição | Regras de Validação |
|-------|------|-----------|---------------------|
| firstOperand | BigDecimal | Primeiro número | Não nulo, escala ≤ 10 |
| operator | Operator | Operação aritmética | Não nulo |
| secondOperand | BigDecimal | Segundo número | Não nulo, escala ≤ 10 |
| result | BigDecimal | Resultado do cálculo | Calculado, null se erro |
| error | String | Mensagem de erro | null se sucesso |

**Regras de Negócio**:
- Divisão por zero: `secondOperand` = 0 e `operator` = DIVIDE → `error` = "Cannot divide by zero", `result` = null
- Overflow: Valor resultante > Double.MAX_VALUE → `error` = "Number too large"
- Precisão: Resultado com até 10 casas decimais, zeros à direita removidos

**Formato de Exibição**: `{firstOperand} {operator} {secondOperand} = {result}` (ex: "5 + 3 = 8")

### Operator (Enum)

Representa as quatro operações aritméticas básicas.

| Valor | Símbolo | Descrição |
|-------|---------|-----------|
| ADD | + | Soma |
| SUBTRACT | - | Subtração |
| MULTIPLY | × | Multiplicação |
| DIVIDE | ÷ | Divisão |

**Validação**: Apenas operadores válidos são aceitos.

## Relationships

```
Calculation ──uses──▶ Operator
```

Cada Calculation possui exatamente 1 Operator. Operator é compartilhado (enum).

## State Transitions

```
[Idle] ──input──▶ [First Operand] ──operator──▶ [Operator Selected] ──second operand──▶ [Second Operand] ──equals──▶ [Result] ou [Error]
```

### Estados da UI

| Estado | Descrição | Transições Possíveis |
|--------|-----------|---------------------|
| Idle | Display mostra "0" | → First Operand |
| First Operand | Usuário digitando primeiro número | → Operator Selected |
| Operator Selected | Usuário selecionou operador | → Second Operand |
| Second Operand | Usuário digitando segundo número | → Result ou Error |
| Result | Cálculo concluído, mostra equação | → Idle (Clear) ou → First Operand (novo número) |
| Error | Erro exibido | → Idle (Clear) ou → First Operand (novo número) |

## Exemplos de Validação

### Caso Válido: Soma
```json
{
  "firstOperand": "5",
  "operator": "ADD",
  "secondOperand": "3",
  "result": "8",
  "error": null,
  "display": "5 + 3 = 8"
}
```

### Caso Inválido: Divisão por Zero
```json
{
  "firstOperand": "8",
  "operator": "DIVIDE",
  "secondOperand": "0",
  "result": null,
  "error": "Cannot divide by zero",
  "display": "Cannot divide by zero"
}
```

### Caso Decimal
```json
{
  "firstOperand": "3.5",
  "operator": "ADD",
  "secondOperand": "2.5",
  "result": "6",
  "error": null,
  "display": "3.5 + 2.5 = 6"
}
```
