package com.mmcoe.Stock;

public class Stock implements holder, Broker, Exchange {

    @Override
    public void viewQuote() {
        System.out.println("Viewing Quote");
    }

    @Override
    public void getQuote() {
        System.out.println("Getting Quote");
    }

    @Override
    public void setQuote() {
        System.out.println("Setting Quote");
    }
}