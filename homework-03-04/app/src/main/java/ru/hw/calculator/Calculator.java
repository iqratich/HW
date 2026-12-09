package ru.hw.calculator;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;

final class Calculator implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final int MAX_INTEGER_DIGITS = 18;
    private static final int MAX_FRACTION_DIGITS = 16;
    private static final BigDecimal LIMIT = BigDecimal.TEN.pow(MAX_INTEGER_DIGITS);

    enum Operation { ADD, SUBTRACT, MULTIPLY, DIVIDE }
    enum Error { OVERFLOW, DIVIDE_BY_ZERO }

    private String entry = "0";
    private BigDecimal left;
    private Operation pending;
    private boolean awaitingOperand;
    private boolean replaceEntry;
    private Error error;

    String display() {
        return entry;
    }

    Error error() {
        return error;
    }

    boolean waitingForOperand() {
        return awaitingOperand;
    }

    void clear() {
        entry = "0";
        left = null;
        pending = null;
        awaitingOperand = false;
        replaceEntry = false;
        error = null;
    }

    void digit(int digit) {
        beginInput();
        if (entry.equals("0") || entry.equals("-0")) {
            entry = entry.startsWith("-") ? "-" + digit : Integer.toString(digit);
            return;
        }
        int decimal = entry.indexOf('.');
        int integerDigits = entry.length() - (entry.startsWith("-") ? 1 : 0);
        if ((decimal < 0 && integerDigits == MAX_INTEGER_DIGITS)
                || (decimal >= 0 && entry.length() - decimal - 1 == MAX_FRACTION_DIGITS)) {
            fail(Error.OVERFLOW);
            return;
        }
        entry += digit;
    }

    void decimal() {
        beginInput();
        if (!entry.contains(".")) {
            entry += ".";
        }
    }

    void sign() {
        if (error != null) {
            return;
        }
        if (awaitingOperand) {
            beginInput();
        }
        entry = entry.startsWith("-") ? entry.substring(1) : "-" + entry;
    }

    void backspace() {
        if (error != null) {
            clear();
            return;
        }
        if (awaitingOperand || replaceEntry) {
            return;
        }
        String shortened = entry.substring(0, entry.length() - 1);
        entry = shortened.isEmpty() || shortened.equals("-") ? "0" : shortened;
    }

    void percent() {
        if (error != null || awaitingOperand) {
            return;
        }
        BigDecimal value = current().movePointLeft(2);
        if (pending == Operation.ADD || pending == Operation.SUBTRACT) {
            value = left.multiply(value);
        }
        showResult(value);
    }

    void square() {
        if (error == null && !awaitingOperand) {
            showResult(current().pow(2));
        }
    }

    void operator(Operation next) {
        if (error != null) {
            return;
        }
        if (pending != null && !awaitingOperand) {
            evaluate();
        }
        if (error == null) {
            left = current();
            pending = next;
            awaitingOperand = true;
        }
    }

    void equalsKey() {
        if (error == null && pending != null && !awaitingOperand) {
            evaluate();
            pending = null;
            left = null;
        }
    }

    private void beginInput() {
        if (error != null) {
            clear();
        }
        if (awaitingOperand || replaceEntry) {
            entry = "0";
            awaitingOperand = false;
            replaceEntry = false;
        }
    }

    private BigDecimal current() {
        return new BigDecimal(entry);
    }

    private void evaluate() {
        BigDecimal right = current();
        if (pending == Operation.DIVIDE && right.signum() == 0) {
            fail(Error.DIVIDE_BY_ZERO);
            return;
        }
        switch (pending) {
            case ADD:
                showResult(left.add(right));
                break;
            case SUBTRACT:
                showResult(left.subtract(right));
                break;
            case MULTIPLY:
                showResult(left.multiply(right));
                break;
            case DIVIDE:
                showResult(left.divide(right, MAX_FRACTION_DIGITS, RoundingMode.HALF_UP));
                break;
        }
    }

    private void showResult(BigDecimal value) {
        BigDecimal rounded = value.setScale(MAX_FRACTION_DIGITS, RoundingMode.HALF_UP);
        if (rounded.abs().compareTo(LIMIT) >= 0) {
            fail(Error.OVERFLOW);
            return;
        }
        entry = rounded.stripTrailingZeros().toPlainString();
        replaceEntry = true;
    }

    private void fail(Error reason) {
        clear();
        error = reason;
    }
}
