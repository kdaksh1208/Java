package com.mmcoe.stock;

public class TestStock {

    public static void main(String[] args) {

        holder h = StockSingleton.getStock();
        h.viewQuote();

        Broker b = StockSingleton.getStock();
        b.getQuote();

        Exchange x = StockSingleton.getStock();
        x.setQuote();

        h.viewQuote();
        b.getQuote();

        System.out.println(h == b);
        System.out.println(b == x);
    }
}