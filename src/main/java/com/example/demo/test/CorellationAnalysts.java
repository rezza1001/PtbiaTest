package com.example.demo.test;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.math3.stat.correlation.PearsonsCorrelation;


public class CorellationAnalysts {

    public static void loadData() throws IOException {

        List<String[]> data = new ArrayList<>();

        // Ganti path file sesuai lokasi file CSV Anda
        String filePath = "src/main/resources/plam_orl_2025.csv";
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            br.readLine(); // skip header
            while ((line = br.readLine()) != null) {
                data.add(line.split(","));
            }
        } catch (IOException e) {
            System.err.println("File not found: " + filePath);
            return;
        }

        // Isi data ke array
        double[] rates = new double[data.size()];
        double[] prices = new double[data.size()];
        for (int i = 0; i < data.size(); i++) {
            rates[i] = Double.parseDouble(data.get(i)[1]);   // kolom ke-2: nilai tukar
            prices[i] = Double.parseDouble(data.get(i)[2]);  // kolom ke-3: harga palm oil
        }

        // Hitung koefisien korelasi Pearson
        PearsonsCorrelation pc = new PearsonsCorrelation();
        double corr = pc.correlation(rates, prices);

        System.out.printf("Pearson correlation coefficient: %.3f\n", corr);

        // Interpretasi hasil
        if (Math.abs(corr) > 0.7) {
            System.out.print("Korelasi kuat ");
        } else if (Math.abs(corr) > 0.4) {
            System.out.print("Korelasi sedang ");
        } else {
            System.out.print("Korelasi lemah ");
        }
        if (corr > 0) System.out.println("(positif)");
        else if (corr < 0) System.out.println("(negatif)");
        else System.out.println("(tidak ada korelasi linear)");

    }

}
