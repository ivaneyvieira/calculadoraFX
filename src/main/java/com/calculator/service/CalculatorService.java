package com.calculator.service;

import com.calculator.model.Calculation;
import com.calculator.model.Operator;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

/**
 * Serviço de cálculo da calculadora.
 * Responsável por executar operações aritméticas e validar entradas.
 */
public class CalculatorService {

    private static final int MAX_DECIMAL_PLACES = 10;
    private static final MathContext MATH_CONTEXT = MathContext.DECIMAL128;

    /**
     * Executa um cálculo com base nos operandos e operador fornecidos.
     * @param firstOperand Primeiro número
     * @param operator Operação aritmética
     * @param secondOperand Segundo número
     * @return Calculation com resultado ou erro
     */
    public Calculation calculate(BigDecimal firstOperand, Operator operator, BigDecimal secondOperand) {
        Calculation calculation = new Calculation(firstOperand, operator, secondOperand);

        if (operator == null) {
            calculation.setError("Operador inválido");
            return calculation;
        }

        try {
            BigDecimal result;
            switch (operator) {
                case ADD:
                    result = firstOperand.add(secondOperand, MATH_CONTEXT);
                    break;
                case SUBTRACT:
                    result = firstOperand.subtract(secondOperand, MATH_CONTEXT);
                    break;
                case MULTIPLY:
                    result = firstOperand.multiply(secondOperand, MATH_CONTEXT);
                    break;
                case DIVIDE:
                    if (secondOperand.compareTo(BigDecimal.ZERO) == 0) {
                        calculation.setError("Cannot divide by zero");
                        return calculation;
                    }
                    result = firstOperand.divide(secondOperand, MAX_DECIMAL_PLACES, RoundingMode.HALF_UP);
                    break;
                default:
                    calculation.setError("Operador desconhecido");
                    return calculation;
            }
            calculation.setResult(result.stripTrailingZeros());
        } catch (ArithmeticException e) {
            calculation.setError("Erro de cálculo: " + e.getMessage());
        }

        return calculation;
    }

    /**
     * Valida se uma string é um número válido.
     * @param input String de entrada
     * @return true se for número válido
     */
    public boolean isValidNumber(String input) {
        if (input == null || input.isEmpty()) {
            return false;
        }
        try {
            new BigDecimal(input);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Converte string para BigDecimal com tratamento de erros.
     * Trata ".5" como "0.5".
     * @param input String de entrada
     * @return BigDecimal convertido ou null se inválido
     */
    public BigDecimal parseNumber(String input) {
        if (input == null || input.isEmpty()) {
            return BigDecimal.ZERO;
        }
        String normalized = input;
        if (normalized.startsWith(".")) {
            normalized = "0" + normalized;
        }
        if (normalized.startsWith("-.")) {
            normalized = "-0" + normalized.substring(1);
        }
        try {
            return new BigDecimal(normalized);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    /**
     * Formata resultado com até 10 casas decimais, removendo zeros à direita.
     * @param value Valor a formatar
     * @return String formatada
     */
    public String formatResult(BigDecimal value) {
        if (value == null) {
            return "0";
        }
        return value
                .setScale(MAX_DECIMAL_PLACES, RoundingMode.HALF_UP)
                .stripTrailingZeros()
                .toPlainString();
    }
}
