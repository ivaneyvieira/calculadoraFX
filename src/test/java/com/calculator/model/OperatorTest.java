package com.calculator.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes unitários para o enum Operator.
 */
class OperatorTest {

    @Test
    void testOperatorSymbols() {
        assertEquals("+", Operator.ADD.getSymbol());
        assertEquals("-", Operator.SUBTRACT.getSymbol());
        assertEquals("×", Operator.MULTIPLY.getSymbol());
        assertEquals("÷", Operator.DIVIDE.getSymbol());
    }

    @Test
    void testOperatorToString() {
        assertEquals("+", Operator.ADD.toString());
        assertEquals("-", Operator.SUBTRACT.toString());
        assertEquals("×", Operator.MULTIPLY.toString());
        assertEquals("÷", Operator.DIVIDE.toString());
    }

    @Test
    void testOperatorValues() {
        assertEquals(4, Operator.values().length);
    }

    @Test
    void testOperatorValueOf() {
        assertEquals(Operator.ADD, Operator.valueOf("ADD"));
        assertEquals(Operator.SUBTRACT, Operator.valueOf("SUBTRACT"));
        assertEquals(Operator.MULTIPLY, Operator.valueOf("MULTIPLY"));
        assertEquals(Operator.DIVIDE, Operator.valueOf("DIVIDE"));
    }
}
