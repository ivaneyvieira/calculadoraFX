package com.calculator.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes unitários para a entidade Calculation.
 */
class CalculationTest {

    @Test
    void testCalculationCreation() {
        Calculation calc = new Calculation(
                new BigDecimal("5"),
                Operator.ADD,
                new BigDecimal("3")
        );

        assertEquals(0, calc.getFirstOperand().compareTo(new BigDecimal("5")));
        assertEquals(Operator.ADD, calc.getOperator());
        assertEquals(0, calc.getSecondOperand().compareTo(new BigDecimal("3")));
        assertNull(calc.getResult());
        assertNull(calc.getError());
    }

    @Test
    void testHasError() {
        Calculation calc = new Calculation();
        assertFalse(calc.hasError());

        calc.setError("Erro");
        assertTrue(calc.hasError());

        calc.setError(null);
        assertFalse(calc.hasError());

        calc.setError("");
        assertFalse(calc.hasError());
    }

    @Test
    void testToDisplayStringWithError() {
        Calculation calc = new Calculation();
        calc.setError("Cannot divide by zero");
        assertEquals("Cannot divide by zero", calc.toDisplayString());
    }

    @Test
    void testToDisplayStringWithResult() {
        Calculation calc = new Calculation(
                new BigDecimal("5"),
                Operator.ADD,
                new BigDecimal("3")
        );
        calc.setResult(new BigDecimal("8"));
        assertEquals("5 + 3 = 8", calc.toDisplayString());
    }
}
