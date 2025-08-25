package com.example.demo.test;

import org.json.JSONObject;

public class Macroeconomic {

     // Fed Funds Rate (FRED)
    public static JSONObject getFedFundsRate(String apiKey, String startDate, String endDate) throws Exception {
        // Build FRED API URL for Fed Funds Rate
        String urlStr = String.format(
            "https://api.stlouisfed.org/fred/series/observations?series_id=FEDFUNDS&api_key=%s&file_type=json&observation_start=%s&observation_end=%s",
            apiKey, startDate, endDate);
            System.out.println("Fetching Fed Funds Rate from: " + urlStr);
        return ApiCall.callApiGET(urlStr);
    }

    // Indeks Perdagangan Luar Negeri Indonesia
    public static double  TradeBalanceIndonesia(String var, String tahun, String bulan) throws Exception {
        String apiKey = "cf2455742fb5bf83b9915a875133b5f8";
        String urlStr = String.format("https://webapi.bps.go.id/v1/api/list/model/data/lang/ind/domain/0000/var/%s/th/%s/key/%s", var, tahun, apiKey);

        JSONObject jsonResponse = ApiCall.callApiGET(urlStr);

        JSONObject datacontent = jsonResponse.getJSONObject("datacontent");
        String key = "9999" + var +"0"+ tahun + bulan;
        System.err.println("Fetching Trade Balance for: " + key);
        // Cek apakah data tersedia
        if (datacontent.has(key)) {
            return datacontent.getDouble(key);
        } else {
            throw new Exception("Data tidak tersedia untuk var=" + var + ", tahun=" + tahun + ", bulan=" + bulan);
        }
    }

     // S&P 500 Index (Yahoo Finance unofficial API)
    public static JSONObject getSP500Daily() throws Exception {
        String urlStr = "https://query1.finance.yahoo.com/v8/finance/chart/^GSPC?interval=1d&range=1mo";
        JSONObject jsonResponse = ApiCall.callApiGET(urlStr);

        return jsonResponse;
    }

    
}
