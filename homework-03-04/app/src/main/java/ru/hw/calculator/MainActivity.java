package ru.hw.calculator;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

public class MainActivity extends Activity {
    private static final String STATE_KEY = "calculator_state";
    private Calculator calculator;
    private TextView display;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        calculator = state == null ? new Calculator() : restoreCalculator(state);
        setContentView(R.layout.activity_main);
        display = findViewById(R.id.display);
        findViewById(R.id.extra_keys).setVisibility(
                getResources().getBoolean(R.bool.show_extra_keys) ? View.VISIBLE : View.GONE);

        int[] digits = { R.id.key_zero, R.id.key_one, R.id.key_two, R.id.key_three,
                R.id.key_four, R.id.key_five, R.id.key_six, R.id.key_seven,
                R.id.key_eight, R.id.key_nine };
        for (int digit = 0; digit < digits.length; digit++) {
            int value = digit;
            bind(digits[digit], () -> calculator.digit(value));
        }
        bind(R.id.key_add, () -> calculator.operator(Calculator.Operation.ADD));
        bind(R.id.key_subtract, () -> calculator.operator(Calculator.Operation.SUBTRACT));
        bind(R.id.key_multiply, () -> calculator.operator(Calculator.Operation.MULTIPLY));
        bind(R.id.key_divide, () -> calculator.operator(Calculator.Operation.DIVIDE));
        bind(R.id.key_clear, calculator::clear);
        bind(R.id.key_sign, calculator::sign);
        bind(R.id.key_percent, calculator::percent);
        bind(R.id.key_decimal, calculator::decimal);
        bind(R.id.key_equals, calculator::equalsKey);
        bind(R.id.key_backspace, calculator::backspace);
        bind(R.id.key_square, calculator::square);
        render();
    }

    @SuppressWarnings("deprecation")
    private Calculator restoreCalculator(Bundle state) {
        Calculator restored = Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU
                ? state.getSerializable(STATE_KEY, Calculator.class)
                : (Calculator) state.getSerializable(STATE_KEY);
        return restored == null ? new Calculator() : restored;
    }

    @Override
    protected void onSaveInstanceState(Bundle state) {
        super.onSaveInstanceState(state);
        state.putSerializable(STATE_KEY, calculator);
    }

    private void bind(int id, Runnable action) {
        findViewById(id).setOnClickListener(view -> {
            action.run();
            render();
        });
    }

    private void render() {
        Calculator.Error error = calculator.error();
        display.setActivated(error != null);
        display.setSelected(calculator.waitingForOperand());
        if (error == null) {
            display.setText(calculator.display());
        } else {
            display.setText(error == Calculator.Error.DIVIDE_BY_ZERO
                    ? R.string.divide_by_zero : R.string.overflow);
        }
    }
}
