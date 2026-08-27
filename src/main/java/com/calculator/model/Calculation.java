package com.calculator.model;

import java.math.BigDecimal;

/**
 * Representa uma única operação aritmética com dois operandos e um operador.
 */
public class Calculation {

    private BigDecimal firstOperand;
    private Operator operator;
    private BigDecimal secondOperand;
    private BigDecimal result;
    private String error;

    public Calculation() {
    }

    public Calculation(BigDecimal firstOperand, Operator operator, BigDecimal secondOperand) {
        this.firstOperand = firstOperand;
        this.operator = operator;
        this.secondOperand = secondOperand;
    }

    public BigDecimal getFirstOperand() {
        return firstOperand;
    }

    public void setFirstOperand(BigDecimal firstOperand) {
        this.firstOperand = firstOperand;
    }

    public Operator getOperator() {
        return operator;
    }

    public void setOperator(Operator operator) {
        this.operator = operator;
    }

    public BigDecimal getSecondOperand() {
        return secondOperand;
    }

    public void setSecondOperand(BigDecimal secondOperand) {
        this.secondOperand = secondOperand;
    }

    public BigDecimal getResult() {
        return result;
    }

    public void setResult(BigDecimal result) {
        this.result = result;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public boolean hasError() {
        return error != null && !error.isEmpty();
    }

    /**
     * Formata o cálculo como equação completa: "a op b = result"
     * @return String formatada
     */
    public String toDisplayString() {
        if (hasError()) {
            return error;
        }
        String symbol = operator != null ? operator.getSymbol() : "";
        String first = firstOperand != null ? firstOperand.toPlainString() : "0";
        String second = secondOperand != null ? secondOperand.toPlainString() : "0";
        String res = result != null ? result.stripTrailingZeros().toPlainString() : "0";
        return first + " " + symbol + " " + second + " = " + res;
    }
}
