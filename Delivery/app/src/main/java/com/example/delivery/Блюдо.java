package com.example.delivery;

public class Блюдо {
    private String название;
    private int цена;
    private int картинка; // Ссылка на иконку

    public Блюдо(String название, int цена, int картинка) {
        this.название = название;
        this.цена = цена;
        this.картинка = картинка;
    }

    public String getНазвание() { return название; }
    public int getЦена() { return цена; }
    public int getКартинка() { return картинка; }
}