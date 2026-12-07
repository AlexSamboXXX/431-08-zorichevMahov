package com.example.delivery;

import java.util.ArrayList;
import java.util.List;

public class Корзина {
    // Общий объект для всех экранов
    private static Корзина экземпляр;
    private List<Блюдо> элементы;

    private Корзина() {
        элементы = new ArrayList<>();
    }

    public static Корзина получитьЭкземпляр() {
        if (экземпляр == null) {
            экземпляр = new Корзина();
        }
        return экземпляр;
    }

    public void добавить(Блюдо блюдо) {
        элементы.add(блюдо);
    }

    public List<Блюдо> получитьВсе() {
        return элементы;
    }

    public int получитьИтоговуюСумму() {
        int сумма = 0;
        for (Блюдо б : элементы) {
            сумма += б.getЦена();
        }
        return сумма;
    }

    public void очистить() {
        элементы.clear();
    }
}