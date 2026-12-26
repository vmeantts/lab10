package com.example.lab10.calculator;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

public class CalculatorController {

    @FXML
    private TextField display;

    private double firstNumber = 0;
    private String operator = "";
    private boolean startNewNumber = true;
    private boolean errorState = false;

    @FXML
    public void initialize() {
        display.setText("0");
        display.setEditable(false);
    }

    @FXML
    private void appendDigit(javafx.event.ActionEvent event) {
        if (errorState) clear();

        Button button = (Button) event.getSource();
        String digit = button.getText();

        if (startNewNumber) {
            display.setText(digit);
            startNewNumber = false;
        } else {
            if (display.getText().replace("-", "").length() < 15) {
                display.appendText(digit);
            }
        }
    }

    @FXML
    private void appendDecimal() {
        if (errorState) clear();

        if (startNewNumber) {
            display.setText("0.");
            startNewNumber = false;
        } else if (!display.getText().contains(".")) {
            display.appendText(".");
        }
    }

    @FXML
    private void chooseOperator(javafx.event.ActionEvent event) {
        if (errorState) return;

        Button button = (Button) event.getSource();
        chooseOperatorBySymbol(button.getText());
    }

    private void chooseOperatorBySymbol(String newOperator) {
        if (errorState) return;

        try {
            double current = Double.parseDouble(display.getText());

            if (!operator.isEmpty() && !startNewNumber) {
                current = calculate(firstNumber, current, operator);
                display.setText(format(current));
            }

            firstNumber = current;
            operator = newOperator;
            startNewNumber = true;

        } catch (ArithmeticException e) {
            showError(e.getMessage());
        } catch (NumberFormatException e) {
            showError("Некорректное число");
        }
    }

    @FXML
    private void calculateResult() {
        if (operator.isEmpty() || startNewNumber || errorState) {
            return;
        }

        try {
            double secondNumber = Double.parseDouble(display.getText());

            double result = calculate(
                    firstNumber,
                    secondNumber,
                    operator
            );

            display.setText(format(result));

            firstNumber = result;
            operator = "";
            startNewNumber = true;

        } catch (ArithmeticException e) {
            showError(e.getMessage());
        } catch (NumberFormatException e) {
            showError("Некорректное число");
        }
    }

    private double calculate(double a, double b, String op) {
        return switch (op) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "*" -> a * b;
            case "/" -> {
                if (b == 0) {
                    throw new ArithmeticException("Деление на ноль!");
                }
                yield a / b;
            }
            default -> b;
        };
    }

    @FXML
    private void changeSign() {
        if (errorState) return;

        String value = display.getText();

        if (value.startsWith("-")) {
            display.setText(value.substring(1));
        } else if (!value.equals("0")) {
            display.setText("-" + value);
        }

        startNewNumber = false;
    }

    @FXML
    private void appendDecimalAction() {
        appendDecimal();
    }

    @FXML
    private void clear() {
        display.setText("0");
        firstNumber = 0;
        operator = "";
        startNewNumber = true;
        errorState = false;
    }

    @FXML
    private void deleteLast() {
        if (errorState) {
            clear();
            return;
        }

        if (startNewNumber) return;

        String value = display.getText();

        if (value.length() <= 1 ||
                (value.length() == 2 && value.startsWith("-"))) {
            display.setText("0");
            startNewNumber = true;
        } else {
            display.setText(value.substring(0, value.length() - 1));
        }
    }

    private String format(double value) {
        if (!Double.isFinite(value)) {
            throw new ArithmeticException("Результат слишком большой");
        }

        if (value == (long) value) {
            return String.valueOf((long) value);
        }

        return String.valueOf(value);
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Ошибка");
        alert.setHeaderText("Ошибка вычисления");
        alert.setContentText(message);
        alert.showAndWait();

        display.setText("Ошибка");
        errorState = true;
        operator = "";
        startNewNumber = true;
    }

    @FXML
    private void handleKeyboard(KeyEvent event) {
        String character = event.getText();

        if (character != null && character.matches("[0-9]")) {
            if (errorState) clear();

            if (startNewNumber) {
                display.setText(character);
                startNewNumber = false;
            } else if (display.getText().replace("-", "").length() < 15) {
                display.appendText(character);
            }
            event.consume();
            return;
        }

        if ("+".equals(character) || "-".equals(character)
                || "*".equals(character) || "/".equals(character)) {
            chooseOperatorBySymbol(character);
            event.consume();
            return;
        }

        if (".".equals(character) || ",".equals(character)) {
            appendDecimal();
            event.consume();
            return;
        }

        if ("=".equals(character)) {
            calculateResult();
            event.consume();
            return;
        }

        KeyCode code = event.getCode();
        switch (code) {
            case ENTER -> calculateResult();
            case BACK_SPACE -> deleteLast();
            case ESCAPE -> clear();
            default -> {
                return;
            }
        }

        event.consume();
    }
}
