package com.example.delivery;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MenuActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        // Создаем 15 объектов блюд
        Блюдо б1 = new Блюдо("Пицца Маргарита", 500, 0);
        Блюдо б2 = new Блюдо("Бургер с говядиной", 350, 0);
        Блюдо б3 = new Блюдо("Картофель фри", 150, 0);
        Блюдо б4 = new Блюдо("Салат Цезарь", 280, 0);
        Блюдо б5 = new Блюдо("Кола 0.5л", 100, 0);
        Блюдо б6 = new Блюдо("Суши Филадельфия", 650, 0);
        Блюдо б7 = new Блюдо("Паста Карбонара", 450, 0);
        Блюдо б8 = new Блюдо("Куриный суп", 220, 0);
        Блюдо б9 = new Блюдо("Стейк Рибай", 1200, 0);
        Блюдо б10 = new Блюдо("Роллы Калифорния", 520, 0);
        Блюдо б11 = new Блюдо("Сырники", 180, 0);
        Блюдо б12 = new Блюдо("Блинчики с мясом", 240, 0);
        Блюдо б13 = new Блюдо("Чай зеленый", 90, 0);
        Блюдо б14 = new Блюдо("Морс клюквенный", 120, 0);
        Блюдо б15 = new Блюдо("Пирожное Тирамису", 250, 0);

        // Массив кнопок для удобства
        int[] buttonIds = {
                R.id.btnAdd1, R.id.btnAdd2, R.id.btnAdd3, R.id.btnAdd4, R.id.btnAdd5,
                R.id.btnAdd6, R.id.btnAdd7, R.id.btnAdd8, R.id.btnAdd9, R.id.btnAdd10,
                R.id.btnAdd11, R.id.btnAdd12, R.id.btnAdd13, R.id.btnAdd14, R.id.btnAdd15
        };

        // Массив блюд в том же порядке
        Блюдо[] блюда = {б1, б2, б3, б4, б5, б6, б7, б8, б9, б10, б11, б12, б13, б14, б15};

        // Привязываем обработчики к кнопкам в цикле (чтобы не писать 15 раз одно и то же)
        for (int i = 0; i < buttonIds.length; i++) {
            Button кнопка = findViewById(buttonIds[i]);
            final Блюдо текущееБлюдо = блюда[i];

            кнопка.setOnClickListener(v -> {
                Корзина.получитьЭкземпляр().добавить(текущееБлюдо);
                Toast.makeText(this, текущееБлюдо.getНазвание() + " добавлено!", Toast.LENGTH_SHORT).show();
            });
        }

        // Кнопка перехода к заказу
        Button btnGoToOrder = findViewById(R.id.btnGoToOrder);
        btnGoToOrder.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, OrderActivity.class);
            startActivity(intent);
        });
    }
}