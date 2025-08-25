package com.example.demo.test;

public class PalmDataModel extends MySerializable {

    private String date;
    private String price;

    public PalmDataModel(String date, String price) {
        this.date = date;
        this.price = price;
    }
    

    public String getDate() {
        return date;
    }

    public String getPrice() {
        return price;
    }
}
