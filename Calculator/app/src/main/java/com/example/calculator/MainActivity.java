package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etNum1, etNum2;
    private TextView tvResult;
    private CalculatorEngine engine;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNum1 = findViewById(R.id.etNum1);
        etNum2 = findViewById(R.id.etNum2);
        tvResult = findViewById(R.id.tvResult);
        engine = new CalculatorEngine();
    }

    // Этот метод вызывается из XML через android:onClick="onOperationClick"
    public void onOperationClick(View view) {
        Button btn = (Button) view;
        String operation = btn.getText().toString();

        if (operation.equals("C")) {
            etNum1.setText("");
            etNum2.setText("");
            tvResult.setText("0");
            return;
        }

        if (operation.equals("История")) {
            String hist = engine.getHistory();
            if (hist.isEmpty()) hist = "История пуста";
            Toast.makeText(this, hist, Toast.LENGTH_LONG).show();
            return;
        }

        String s1 = etNum1.getText().toString();
        String s2 = etNum2.getText().toString();

        if (s1.isEmpty()) {
            Toast.makeText(this, "Введите первое число", Toast.LENGTH_SHORT).show();
            return;
        }

        double num1 = Double.parseDouble(s1);
        double num2 = 0;
        if (!s2.isEmpty()) {
            num2 = Double.parseDouble(s2);
        }

        double result = 0;
        String expression = "";

        switch (operation) {
            case "+": result = engine.add(num1, num2); expression = num1 + " + " + num2; break;
            case "-": result = engine.subtract(num1, num2); expression = num1 + " - " + num2; break;
            case "*": result = engine.multiply(num1, num2); expression = num1 + " * " + num2; break;
            case "/": result = engine.divide(num1, num2); expression = num1 + " / " + num2; break;
            case "x^y": result = engine.power(num1, num2); expression = num1 + " ^ " + num2; break;
            case "√": result = engine.sqrt(num1); expression = "√" + num1; break;
            case "n!": result = engine.factorial((int) num1); expression = num1 + "!"; break;
            case "В память":
                engine.saveToHistory(num1 + " сохранено");
                Toast.makeText(this, "Сохранено", Toast.LENGTH_SHORT).show();
                return;
        }

        // Обработка специальных значений (Деление на 0 и т.д.)
        String resultString;
        if (Double.isInfinite(result)) {
            resultString = "∞ (Бесконечность)";
        } else if (Double.isNaN(result)) {
            resultString = "Не определено";
        } else {
            // Убираем лишние нули после запятой
            if (result == (long) result) {
                resultString = String.format("%d", (long) result);
            } else {
                resultString = String.valueOf(result);
            }
        }

        tvResult.setText(resultString);
        engine.saveToHistory(expression + " = " + resultString);
    }
}