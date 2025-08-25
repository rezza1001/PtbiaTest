package com.example.demo.test;

import java.util.ArrayList;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

public class ScrapePalmOilIndexMundi {


    public static ArrayList<PalmDataModel> scrapePalmOilData() throws Exception {
        ArrayList<PalmDataModel> dataList = new ArrayList<>();
        String url = "https://www.indexmundi.com/commodities/?commodity=palm-oil&months=60";
        // Disable SSL certificate validation (for testing only)
        javax.net.ssl.HttpsURLConnection.setDefaultHostnameVerifier(
            (hostname, session) -> true);
        javax.net.ssl.SSLContext context = javax.net.ssl.SSLContext.getInstance("TLS");
        context.init(null, new javax.net.ssl.TrustManager[] {
            new javax.net.ssl.X509TrustManager() {
                @Override
                public java.security.cert.X509Certificate[] getAcceptedIssuers() { return null; }
                @Override
                public void checkClientTrusted(java.security.cert.X509Certificate[] certs, String authType) { }
                @Override
                public void checkServerTrusted(java.security.cert.X509Certificate[] certs, String authType) { }
            }
        }, new java.security.SecureRandom());
        javax.net.ssl.HttpsURLConnection.setDefaultSSLSocketFactory(context.getSocketFactory());

        Document doc = Jsoup.connect(url)
                            .userAgent("Mozilla/5.0")
                            .get();

        Element table = doc.selectFirst("table.tblData");
        if (table == null) {
            System.out.println("Tabel harga tidak ditemukan!");
            return dataList;
        }

        Elements rows = table.select("tr");
        for (int i = 1; i < rows.size(); i++) {
            Elements cols = rows.get(i).select("td");
            if (cols.size() >= 2) {
                String date = cols.get(0).text();
                String price = cols.get(1).text();
                PalmDataModel data = new PalmDataModel(date, price);
                dataList.add(data);
            }
        }
        return dataList;
    }
}
