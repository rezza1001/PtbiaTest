package com.example.demo.test;


import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONObject;

public class daily_fx_report {

    public static void main(String[] args) {
       test6();
    }

    
    /*
    * TODO Exchange Rate Data Collection (X)
    */

    private static void test1(){
         try {
            // Contoh: Ambil kurs hari ini
            String today = java.time.LocalDate.now().toString();
            ArrayList<ExchangeRateModel> ratesToday = ExchangeRate.getExchangeRate(today, today);
            if (!ratesToday.isEmpty()) {
                System.out.println("Kurs IDR ke USD hari ini (" + today + "): " + ratesToday.get(0).getRate());
            } else {
                System.out.println("Data kurs hari ini tidak tersedia.");
            }

            // Contoh: Ambil kurs 1 bulan terakhir (setiap minggu)
            System.out.println("\nKurs IDR ke USD dalam 1 bulan terakhir (per minggu):");
            for (int i = 0; i < 4; i++) {
                String endDate = java.time.LocalDate.now().minusWeeks(i).toString();
                String startDate = endDate;
                ArrayList<ExchangeRateModel> rates = ExchangeRate.getExchangeRate(startDate, endDate);
                if (!rates.isEmpty()) {
                    System.out.println(endDate + ": " + rates.get(0).getRate());
                } else {
                    System.out.println(endDate + ": Data tidak tersedia.");
                }
            }

            // Contoh: Ambil kurs 3 tahun terakhir (setiap 6 bulan)
            System.out.println("\nKurs IDR ke USD dalam 3 tahun terakhir (tiap 6 bulan):");
            for (int i = 0; i <= 6; i++) {
                String endDate = java.time.LocalDate.now().minusMonths(i * 6).toString();
                String startDate = endDate;
                ArrayList<ExchangeRateModel> rates = ExchangeRate.getExchangeRate(startDate, endDate);
                if (!rates.isEmpty()) {
                    System.out.println(endDate + ": " + rates.get(0).getRate());
                } else {
                    System.out.println(endDate + ": Data tidak tersedia.");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /*
    * TODO Additional Data for Multivariate Regression
    */

    private static void test2(){
        try {
            String fredApiKey = "1a260d18921344742da4ab38144abb40";
            JSONObject fedData = Macroeconomic.getFedFundsRate(fredApiKey, "2025-07-01", "2025-08-01");
            JSONArray ja = fedData.getJSONArray("observations");
            for (int i=0; i<ja.length(); i++){
                String tanggal = ja.getJSONObject(i).getString("date");
                String nilai = ja.getJSONObject(i).getString("value");
                System.out.println("Inflation rates Tanggal: " + tanggal + ", Inflasi: " + nilai);
            }

            System.out.println();
            String year = "125";
            String EKSPOR_VAR = "196";
            String IMPOR_VAR = "197";
            String BULAN = "1"; 

            double ekspor = Macroeconomic.TradeBalanceIndonesia(EKSPOR_VAR, year, BULAN);

            System.out.println("Neraca Perdagangan Indonesia (Januari 2025):");
            System.out.println("Ekspor : " + ekspor + " juta US$");

            double impor = Macroeconomic.TradeBalanceIndonesia(IMPOR_VAR, year, BULAN);
            System.out.println("Impor  : " + impor + " juta US$");

            double tradeBalance = ekspor - impor;
            System.out.println("Trade Balance: " + tradeBalance + " juta US$");



            JSONObject root = Macroeconomic.getSP500Daily();
            JSONObject chart = root.getJSONObject("chart");
            JSONArray result = chart.getJSONArray("result");
            JSONObject meta = result.getJSONObject(0).getJSONObject("meta");
            String symbol = meta.getString("symbol");
            double lastPrice = meta.getDouble("regularMarketPrice");

            System.out.println("Symbol: " + symbol);
            System.out.println("Last Price: " + lastPrice);

            // Ambil harga close harian
            JSONArray timestamps = result.getJSONObject(0).getJSONArray("timestamp");
            JSONArray closeArr = result.getJSONObject(0)
                    .getJSONObject("indicators")
                    .getJSONArray("quote")
                    .getJSONObject(0)
                    .getJSONArray("close");

            for (int i = 0; i < timestamps.length(); i++) {
                long ts = timestamps.getLong(i);
                double close = closeArr.getDouble(i);
                System.out.println("Timestamp: " + ts + ", Close: " + close);
            }


        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    /*
    * TODO Commodity Price Data Collection
    */

    private static void test3() {
        try {
            ArrayList<PalmDataModel> palmData = ScrapePalmOilIndexMundi.scrapePalmOilData();
            for (PalmDataModel data : palmData) {
                System.out.println("Tanggal: " + data.getDate() + ", Harga: " + data.getPrice());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    
   /*
    * TODO Data Analysis
    */

    private static void test4(){
        try {
            CorellationAnalysts.loadData();
        } catch (Exception e) {
            e.printStackTrace();
        }
   }


   /*
    * TODO Report & Email Delivery
    */

   private static void test6(){
        SendDailyReportEmail.run();
   }
}
