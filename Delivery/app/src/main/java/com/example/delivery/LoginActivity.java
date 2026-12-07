package com.example.delivery;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private EditText etLogin, etPassword;
    private Button btnLogin, btnRegister;
    private БазаДанных базаДанных;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etLogin = findViewById(R.id.etLogin);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnRegister = findViewById(R.id.btnRegister);

        базаДанных = new БазаДанных(this);

        // Обработка кнопки ВОЙТИ
        btnLogin.setOnClickListener(v -> {
            String логин = etLogin.getText().toString().trim();
            String пароль = etPassword.getText().toString().trim();

            // Простая проверка на пустоту и длину пароля
            if (логин.isEmpty() || пароль.isEmpty()) {
                Toast.makeText(this, "Заполните все поля!", Toast.LENGTH_SHORT).show();
                return; // Поля не очищаются
            }
            if (пароль.length() < 5) {
                Toast.makeText(this, "Пароль должен быть не короче 5 символов!", Toast.LENGTH_SHORT).show();
                return;
            }

            // Проверка в базе данных (жесткая авторизация)
            boolean существует = базаДанных.проверитьВход(логин, пароль);
            if (существует) {
                Toast.makeText(this, "Успешный вход!", Toast.LENGTH_SHORT).show();
                // Переход в меню (мы создадим его позже, пока просто заглушка)
                Intent intent = new Intent(LoginActivity.this, MenuActivity.class);
                startActivity(intent);
                finish(); // Закрываем экран входа, чтобы по кнопке "Назад" не вернуться сюда
            } else {
                Toast.makeText(this, "Неверный логин или пароль!", Toast.LENGTH_SHORT).show();
            }
        });

        // Обработка кнопки РЕГИСТРАЦИЯ
        btnRegister.setOnClickListener(v -> {
            String логин = etLogin.getText().toString().trim();
            String пароль = etPassword.getText().toString().trim();

            if (логин.isEmpty() || пароль.isEmpty()) {
                Toast.makeText(this, "Заполните все поля для регистрации!", Toast.LENGTH_SHORT).show();
                return;
            }
            if (пароль.length() < 5) {
                Toast.makeText(this, "Пароль должен быть не короче 5 символов!", Toast.LENGTH_SHORT).show();
                return;
            }

            // Добавляем пользователя в БД
            boolean успех = базаДанных.зарегистрировать(логин, пароль);
            if (успех) {
                Toast.makeText(this, "Регистрация успешна! Теперь войдите.", Toast.LENGTH_SHORT).show();
                etPassword.setText(""); // Очищаем только пароль для безопасности
            } else {
                Toast.makeText(this, "Ошибка регистрации (возможно, логин занят)", Toast.LENGTH_SHORT).show();
            }
        });
    }
}