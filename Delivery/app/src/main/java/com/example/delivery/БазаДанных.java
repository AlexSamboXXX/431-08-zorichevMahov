package com.example.delivery;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class БазаДанных extends SQLiteOpenHelper {

    private static final String ИМЯ_БД = "Delivery.db";
    private static final int ВЕРСИЯ_БД = 1;

    // Таблица пользователей
    private static final String ТАБЛИЦА_ПОЛЬЗОВАТЕЛЕЙ = "users";
    private static final String КОЛ_ЛОГИН = "login";
    private static final String КОЛ_ПАРОЛЬ = "password";

    // Таблица заказов
    private static final String ТАБЛИЦА_ЗАКАЗОВ = "orders";
    private static final String КОЛ_ЗАКАЗ_ЛОГИН = "user_login";
    private static final String КОЛ_ЗАКАЗ_СУММА = "total";
    private static final String КОЛ_ЗАКАЗ_ДАТА = "date";

    public БазаДанных(Context context) {
        super(context, ИМЯ_БД, null, ВЕРСИЯ_БД);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Создаем таблицу пользователей
        String создатьПользователей = "CREATE TABLE " + ТАБЛИЦА_ПОЛЬЗОВАТЕЛЕЙ + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                КОЛ_ЛОГИН + " TEXT, " +
                КОЛ_ПАРОЛЬ + " TEXT)";
        db.execSQL(создатьПользователей);

        // Создаем таблицу заказов
        String создатьЗаказы = "CREATE TABLE " + ТАБЛИЦА_ЗАКАЗОВ + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                КОЛ_ЗАКАЗ_ЛОГИН + " TEXT, " +
                КОЛ_ЗАКАЗ_СУММА + " INTEGER, " +
                КОЛ_ЗАКАЗ_ДАТА + " TEXT)";
        db.execSQL(создатьЗаказы);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + ТАБЛИЦА_ПОЛЬЗОВАТЕЛЕЙ);
        db.execSQL("DROP TABLE IF EXISTS " + ТАБЛИЦА_ЗАКАЗОВ);
        onCreate(db);
    }

    // --- МЕТОДЫ ДЛЯ ПОЛЬЗОВАТЕЛЕЙ ---

    // Регистрация нового пользователя
    public boolean зарегистрировать(String логин, String пароль) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(КОЛ_ЛОГИН, логин);
        values.put(КОЛ_ПАРОЛЬ, пароль);
        long result = db.insert(ТАБЛИЦА_ПОЛЬЗОВАТЕЛЕЙ, null, values);
        return result != -1;
    }

    // Проверка входа
    public boolean проверитьВход(String логин, String пароль) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + ТАБЛИЦА_ПОЛЬЗОВАТЕЛЕЙ + " WHERE " +
                КОЛ_ЛОГИН + "=? AND " + КОЛ_ПАРОЛЬ + "=?", new String[]{логин, пароль});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    // --- МЕТОДЫ ДЛЯ ЗАКАЗОВ ---

    // Сохранение заказа в историю
    public void сохранитьЗаказ(String логин, int сумма) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(КОЛ_ЗАКАЗ_ЛОГИН, логин);
        values.put(КОЛ_ЗАКАЗ_СУММА, сумма);
        values.put(КОЛ_ЗАКАЗ_ДАТА, String.valueOf(System.currentTimeMillis()));
        db.insert(ТАБЛИЦА_ЗАКАЗОВ, null, values);
    }
}