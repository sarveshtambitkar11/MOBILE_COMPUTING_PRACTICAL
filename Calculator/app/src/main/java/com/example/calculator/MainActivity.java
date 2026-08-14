package com.example.calculator;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    EditText e1, e2;
    Button add, sub, mul, div;
    TextView result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        e1 = findViewById(R.id.editTextNumber);
        e2 = findViewById(R.id.editTextNumber2);

        add = findViewById(R.id.btnAdd);
        sub = findViewById(R.id.btnSub);
        mul = findViewById(R.id.btnMul);
        div = findViewById(R.id.btnDiv);

        result = findViewById(R.id.textView2);

        add.setOnClickListener(v -> calculate('+'));
        sub.setOnClickListener(v -> calculate('-'));
        mul.setOnClickListener(v -> calculate('*'));
        div.setOnClickListener(v -> calculate('/'));
    }

    private void calculate(char operator) {

        String s1 = e1.getText().toString().trim();
        String s2 = e2.getText().toString().trim();

        if (s1.isEmpty() || s2.isEmpty()) {
            result.setText("Enter both numbers");
            return;
        }

        double num1 = Double.parseDouble(s1);
        double num2 = Double.parseDouble(s2);

        double ans = 0;

        switch (operator) {

            case '+':
                ans = num1 + num2;
                break;

            case '-':
                ans = num1 - num2;
                break;

            case '*':
                ans = num1 * num2;
                break;

            case '/':
                if (num2 == 0) {
                    result.setText("Cannot divide by zero");
                    return;
                }
                ans = num1 / num2;
                break;
        }

        result.setText("Result = " + ans);
    }
}