package com.example.delivery;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class OrderActivity extends AppCompatActivity {

    private TextView tvOrderList, tvTotalSum;
    private Button btnCheckout, btnBack;
    private БазаДанных базаДанных;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order);

        tvOrderList = findViewById(R.id.tvOrderList);
        tvTotalSum = findViewById(R.id.tvTotalSum);
        btnCheckout = findViewById(R.id.btnCheckout);
        btnBack = findViewById(R.id.btnBack);

        базаДанных = new БазаДанных(this);

        // Обновляем список при открытии
        обновитьЭкран();

        // Кнопка Оформить
        btnCheckout.setOnClickListener(v -> {
            int сумма = Корзина.получитьЭкземпляр().получитьИтоговуюСумму();

            if (сумма == 0) {
                Toast.makeText(this, "Корзина пуста!", Toast.LENGTH_SHORT).show();
                return;
            }

            // Сохраняем в БД (для истории)
            // В реальном проекте логин нужно передавать через Intent, но для простоты сохраним "user"
            базаДанных.сохранитьЗаказ("user", сумма);

            // Показываем уведомление об успехе
            Toast.makeText(this, "Заказ оформлен: " + сумма + " руб.", Toast.LENGTH_LONG).show();

            // Очищаем корзину после оформления
            Корзина.получитьЭкземпляр().очистить();

            // Возвращаемся в меню
            finish();
        });

        // Кнопка Назад (просто закрывает этот экран, корзина остается)
        btnBack.setOnClickListener(v -> finish());
    }

    private void обновитьЭкран() {
        StringBuilder текст = new StringBuilder();
        int сумма = Корзина.получитьЭкземпляр().получитьИтоговуюСумму();

        if (Корзина.получитьЭкземпляр().получитьВсе().isEmpty()) {
            текст.append("Корзина пока пуста.\nДобавьте блюда из меню.");
        } else {
            // Группируем одинаковые блюда (например, если 2 Пиццы)
            // Для простоты выведем просто списком
            for (Блюдо б : Корзина.получитьЭкземпляр().получитьВсе()) {
                текст.append("• ").append(б.getНазвание()).append(" - ").append(б.getЦена()).append(" руб.\n");
            }
        }

        tvOrderList.setText(текст.toString());
        tvTotalSum.setText("Итого: " + сумма + " руб.");
    }
}