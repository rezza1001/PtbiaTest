package com.example.demo.test;

import java.util.ArrayList;

import org.json.JSONObject;

public class ExchangeRate {

     // Soal 1 : Ambil kurs IDR ke USD pada tanggal tertentu
    public static ArrayList<ExchangeRateModel> getExchangeRate(String startDate, String endDate) {
        ArrayList<ExchangeRateModel> list = new ArrayList<>();

        String accessKey = "b65f3dae64d1ff14e44bd0a3cb022c61";
        String urlStr = String.format(
            "https://api.exchangerate.host/timeframe?access_key=%s&currencies=IDR,USD&start_date=%s&end_date=%s&base=IDR",
            accessKey, startDate, endDate
        );

        try {
            JSONObject obj = ApiCall.callApiGET(urlStr);
            if (obj.getBoolean("success")) {
                JSONObject quotes = obj.getJSONObject("quotes");
                for (String date : quotes.keySet()) {
                    JSONObject rateObj = quotes.getJSONObject(date);

                    double usdIdr = rateObj.getDouble("USDIDR");
                    double idrUsd = 1.0 / usdIdr;
                    list.add(new ExchangeRateModel(date, idrUsd));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    
}
