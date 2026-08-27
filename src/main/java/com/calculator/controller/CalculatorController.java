package com.calculator.controller;

import com.calculator.model.Calculation;
import com.calculator.model.Operator;
import com.calculator.service.CalculatorService;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;

import java.math.BigDecimal;

/**
 * Controller da calculadora JavaFX.
 * Gerencia interações do usuário e atualiza a interface.
 */
public class CalculatorController {

    @FXML
    private Label equationDisplay;

    @FXML
    private Label resultDisplay;

    @FXML
    private GridPane buttonGrid;

    @FXML
    private Button btnPercent;

    private final CalculatorService calculatorService = new CalculatorService();

    private BigDecimal firstOperand = BigDecimal.ZERO;
    private Operator currentOperator = null;
    private String currentInput = "";
    private boolean lastActionWasEquals = false;

    @FXML
    public void initialize() {
        btnPercent.setText("%");
        updateDisplay();
    }

    @FXML
    private void onDigit(javafx.event.ActionEvent event) {
        javafx.scene.control.Button button = (javafx.scene.control.Button) event.getSource();
        String digit = button.getText();

        if (lastActionWasEquals) {
            currentInput = "";
            lastActionWasEquals = false;
        }

        currentInput += digit;
        resultDisplay.setText(currentInput);
    }

    @FXML
    private void onDecimal(javafx.event.ActionEvent event) {
        if (lastActionWasEquals) {
            currentInput = "";
            lastActionWasEquals = false;
        }

        if (currentInput.isEmpty()) {
            currentInput = "0.";
        } else if (!currentInput.contains(".")) {
            currentInput += ".";
        }
        resultDisplay.setText(currentInput);
    }

    @FXML
    private void onOperator(javafx.event.ActionEvent event) {
        javafx.scene.control.Button button = (javafx.scene.control.Button) event.getSource();
        String operatorText = button.getText();

        if (!currentInput.isEmpty()) {
            BigDecimal parsed = calculatorService.parseNumber(currentInput);
            if (parsed != null) {
                firstOperand = parsed;
            }
            currentInput = "";
        }

        currentOperator = switch (operatorText) {
            case "+" -> Operator.ADD;
            case "-" -> Operator.SUBTRACT;
            case "×" -> Operator.MULTIPLY;
            case "÷" -> Operator.DIVIDE;
            default -> null;
        };

        lastActionWasEquals = false;
        updateDisplay();
    }

    @FXML
    private void onEquals(javafx.event.ActionEvent event) {
        if (currentOperator == null) {
            return;
        }

        if (currentInput.isEmpty() && !lastActionWasEquals) {
            resultDisplay.setText("0");
            return;
        }

        BigDecimal secondOperand;
        if (lastActionWasEquals) {
            secondOperand = firstOperand;
        } else {
            secondOperand = calculatorService.parseNumber(currentInput);
        }

        Calculation calculation = calculatorService.calculate(firstOperand, currentOperator, secondOperand);

        if (calculation.hasError()) {
            resultDisplay.setText(calculation.getError());
            equationDisplay.setText(calculation.getError());
        } else {
            firstOperand = calculation.getResult();
            resultDisplay.setText(calculatorService.formatResult(calculation.getResult()));
            equationDisplay.setText(calculation.toDisplayString());
        }

        currentInput = "";
        currentOperator = null;
        lastActionWasEquals = true;
    }

    @FXML
    private void onClear(javafx.event.ActionEvent event) {
        firstOperand = BigDecimal.ZERO;
        currentOperator = null;
        currentInput = "";
        lastActionWasEquals = false;
        updateDisplay();
    }

    @FXML
    private void onNegate(javafx.event.ActionEvent event) {
        if (!currentInput.isEmpty()) {
            BigDecimal value = calculatorService.parseNumber(currentInput);
            if (value != null) {
                currentInput = value.negate().toPlainString();
                resultDisplay.setText(currentInput);
            }
        }
    }

    @FXML
    private void onPercent(javafx.event.ActionEvent event) {
        if (!currentInput.isEmpty()) {
            BigDecimal value = calculatorService.parseNumber(currentInput);
            if (value != null) {
                currentInput = value.divide(BigDecimal.valueOf(100), 10, java.math.RoundingMode.HALF_UP)
                        .stripTrailingZeros()
                        .toPlainString();
                resultDisplay.setText(currentInput);
            }
        }
    }

    private void updateDisplay() {
        equationDisplay.setText("0");
        resultDisplay.setText(currentInput.isEmpty() ? "0" : currentInput);
    }
}
