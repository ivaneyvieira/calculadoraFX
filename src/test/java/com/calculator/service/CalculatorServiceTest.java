package com.calculator.service;

import com.calculator.model.Calculation;
import com.calculator.model.Operator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes unitários para o CalculatorService.
 */
class CalculatorServiceTest {

    private CalculatorService service;

    @BeforeEach
    void setUp() {
        service = new CalculatorService();
    }

    // T010: Teste de soma
    @Test
    void testAddition() {
        BigDecimal a = new BigDecimal("5");
        BigDecimal b = new BigDecimal("3");

        Calculation result = service.calculate(a, Operator.ADD, b);

        assertFalse(result.hasError());
        assertEquals(0, result.getResult().compareTo(new BigDecimal("8")));
    }

    @Test
    void testAdditionWithDecimals() {
        BigDecimal a = new BigDecimal("3.5");
        BigDecimal b = new BigDecimal("2.5");

        Calculation result = service.calculate(a, Operator.ADD, b);

        assertFalse(result.hasError());
        assertEquals(0, result.getResult().compareTo(new BigDecimal("6")));
    }

    // T011: Teste de subtração
    @Test
    void testSubtraction() {
        BigDecimal a = new BigDecimal("10");
        BigDecimal b = new BigDecimal("4");

        Calculation result = service.calculate(a, Operator.SUBTRACT, b);

        assertFalse(result.hasError());
        assertEquals(0, result.getResult().compareTo(new BigDecimal("6")));
    }

    @Test
    void testSubtractionWithNegativeResult() {
        BigDecimal a = new BigDecimal("3");
        BigDecimal b = new BigDecimal("5");

        Calculation result = service.calculate(a, Operator.SUBTRACT, b);

        assertFalse(result.hasError());
        assertEquals(0, result.getResult().compareTo(new BigDecimal("-2")));
    }

    // T012: Teste de multiplicação
    @Test
    void testMultiplication() {
        BigDecimal a = new BigDecimal("6");
        BigDecimal b = new BigDecimal("7");

        Calculation result = service.calculate(a, Operator.MULTIPLY, b);

        assertFalse(result.hasError());
        assertEquals(0, result.getResult().compareTo(new BigDecimal("42")));
    }

    @Test
    void testMultiplicationByZero() {
        BigDecimal a = new BigDecimal("5");
        BigDecimal b = new BigDecimal("0");

        Calculation result = service.calculate(a, Operator.MULTIPLY, b);

        assertFalse(result.hasError());
        assertEquals(0, result.getResult().compareTo(new BigDecimal("0")));
    }

    // T013: Teste de divisão
    @Test
    void testDivision() {
        BigDecimal a = new BigDecimal("15");
        BigDecimal b = new BigDecimal("3");

        Calculation result = service.calculate(a, Operator.DIVIDE, b);

        assertFalse(result.hasError());
        assertEquals(0, result.getResult().compareTo(new BigDecimal("5")));
    }

    @Test
    void testDivisionWithRemainder() {
        BigDecimal a = new BigDecimal("10");
        BigDecimal b = new BigDecimal("3");

        Calculation result = service.calculate(a, Operator.DIVIDE, b);

        assertFalse(result.hasError());
        assertEquals(0, result.getResult().compareTo(new BigDecimal("3.3333333333")));
    }

    @Test
    void testDivisionByZero() {
        BigDecimal a = new BigDecimal("8");
        BigDecimal b = new BigDecimal("0");

        Calculation result = service.calculate(a, Operator.DIVIDE, b);

        assertTrue(result.hasError());
        assertEquals("Cannot divide by zero", result.getError());
    }

    // Testes auxiliares
    @Test
    void testFormatResult() {
        assertEquals("0", service.formatResult(null));
        assertEquals("5", service.formatResult(new BigDecimal("5")));
        assertEquals("3.1415926535", service.formatResult(new BigDecimal("3.14159265351234")));
    }

    @Test
    void testParseNumber() {
        assertEquals(0, BigDecimal.ZERO.compareTo(service.parseNumber(null)));
        assertEquals(0, BigDecimal.ZERO.compareTo(service.parseNumber("")));
        assertEquals(0, new BigDecimal("5").compareTo(service.parseNumber("5")));
        assertEquals(0, new BigDecimal("0.5").compareTo(service.parseNumber(".5")));
        assertEquals(0, new BigDecimal("-0.5").compareTo(service.parseNumber("-.5")));
    }

    @Test
    void testIsValidNumber() {
        assertTrue(service.isValidNumber("123"));
        assertTrue(service.isValidNumber("3.14"));
        assertTrue(service.isValidNumber("-5"));
        assertTrue(service.isValidNumber(".5"));
        assertFalse(service.isValidNumber(null));
        assertFalse(service.isValidNumber(""));
        assertFalse(service.isValidNumber("abc"));
        assertFalse(service.isValidNumber("1.2.3"));
    }
}
