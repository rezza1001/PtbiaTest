package com.example.demo.test;

public class ExchangeRateModel extends MySerializable {
    private String date;
    private double rate;

    public ExchangeRateModel(String date, double rate) {
        this.date = date;
        this.rate = rate;
    }

    public String getDate() {
        return date;
    }

    public double getRate() {
        return rate;
    }
}
