package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class MainActivity extends AppCompatActivity {

    TextView tvDisplay;

    MaterialButton button_ac, button_divide, button_multiply, button_minus, button_plus, button_equal;
    MaterialButton button_0, button_1, button_2, button_3, button_4,
            button_5, button_6, button_7, button_8, button_9;
    MaterialButton button_dot, button_00, button_percent, button_backspace;

    String input = "";
    String expression = "";

    double firstNumber = 0;
    String operator = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvDisplay = findViewById(R.id.tvDisplay);

        // numbers
        button_0 = findViewById(R.id.button_0);
        button_1 = findViewById(R.id.button_1);
        button_2 = findViewById(R.id.button_2);
        button_3 = findViewById(R.id.button_3);
        button_4 = findViewById(R.id.button_4);
        button_5 = findViewById(R.id.button_5);
        button_6 = findViewById(R.id.button_6);
        button_7 = findViewById(R.id.button_7);
        button_8 = findViewById(R.id.button_8);
        button_9 = findViewById(R.id.button_9);

        // extra buttons
        button_dot = findViewById(R.id.button_dot);
        button_00 = findViewById(R.id.button_00);
        button_percent = findViewById(R.id.button_percent);

        // operators
        button_plus = findViewById(R.id.button_plus);
        button_minus = findViewById(R.id.button_minus);
        button_multiply = findViewById(R.id.button_multiply);
        button_divide = findViewById(R.id.button_divide);
        button_equal = findViewById(R.id.button_equal);
        button_ac = findViewById(R.id.button_ac);

        // backspace
        button_backspace = findViewById(R.id.button_backspace);

        // NUMBER CLICK
        View.OnClickListener numberClick = v -> {
            MaterialButton btn = (MaterialButton) v;
            input += btn.getText().toString();
            expression += btn.getText().toString();
            tvDisplay.setText(expression);
        };

        button_0.setOnClickListener(numberClick);
        button_1.setOnClickListener(numberClick);
        button_2.setOnClickListener(numberClick);
        button_3.setOnClickListener(numberClick);
        button_4.setOnClickListener(numberClick);
        button_5.setOnClickListener(numberClick);
        button_6.setOnClickListener(numberClick);
        button_7.setOnClickListener(numberClick);
        button_8.setOnClickListener(numberClick);
        button_9.setOnClickListener(numberClick);

        // DOUBLE ZERO
        button_00.setOnClickListener(v -> {
            input += "00";
            expression += "00";
            tvDisplay.setText(expression);
        });

        // DOT (.)
        button_dot.setOnClickListener(v -> {
            if (!input.contains(".")) {
                input += ".";
                expression += ".";
                tvDisplay.setText(expression);
            }
        });

        // BACKSPACE
        button_backspace.setOnClickListener(v -> {
            if (!input.isEmpty()) {
                input = input.substring(0, input.length() - 1);
                expression = expression.substring(0, expression.length() - 1);
                tvDisplay.setText(expression.isEmpty() ? "0" : expression);
            }
        });

        // OPERATOR CLICK (+, -, *, /, %)
        View.OnClickListener operatorClick = v -> {
            if (input.isEmpty()) return;

            MaterialButton btn = (MaterialButton) v;

            firstNumber = Double.parseDouble(input);
            operator = btn.getText().toString();

            expression += " " + operator + " ";
            input = "";

            tvDisplay.setText(expression);
        };

        button_plus.setOnClickListener(operatorClick);
        button_minus.setOnClickListener(operatorClick);
        button_multiply.setOnClickListener(operatorClick);
        button_divide.setOnClickListener(operatorClick);
        button_percent.setOnClickListener(operatorClick); // NOW MOD OPERATOR

        // EQUAL
        button_equal.setOnClickListener(v -> {
            if (input.isEmpty() || operator.isEmpty()) return;

            double secondNumber = Double.parseDouble(input);
            double result = 0;

            switch (operator) {
                case "+":
                    result = firstNumber + secondNumber;
                    break;
                case "-":
                    result = firstNumber - secondNumber;
                    break;
                case "*":
                    result = firstNumber * secondNumber;
                    break;
                case "/":
                    if (secondNumber == 0) {
                        tvDisplay.setText("Error");
                        return;
                    }
                    result = firstNumber / secondNumber;
                    break;
                case "%":
                    if (secondNumber == 0) {
                        tvDisplay.setText("Error");
                        return;
                    }
                    result = firstNumber % secondNumber;
                    break;
            }

            tvDisplay.setText(expression + " = " + result);

            input = String.valueOf(result);
            expression = input;
            operator = "";
        });

        // AC
        button_ac.setOnClickListener(v -> {
            input = "";
            expression = "";
            firstNumber = 0;
            operator = "";
            tvDisplay.setText("0");
        });
    }
}