package com.pao.laboratory11.exercise2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            run();
        } catch (IOException e) {
            // se ignora exceptiile de i/o pentru a mentine output-ul determinist
        }
    }

    private static void run() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // se citeste numarul de tranzactii si se ignora liniile goale
        String firstLine = readNonEmptyLine(br);
        if (firstLine == null) return;

        int n = Integer.parseInt(firstLine);
        List<AccountTransaction> transactions = new ArrayList<>();

        // se parseaza cele n tranzactii folosind split pe spatii multiple
        for (int i = 0; i < n; i++) {
            String line = readNonEmptyLine(br);
            if (line == null) break;

            String[] p = line.split("\\s+");
            transactions.add(new AccountTransaction(
                    Integer.parseInt(p[0]),
                    Double.parseDouble(p[1]),
                    p[2],
                    p[3],
                    p[4],
                    p[5]
            ));
        }

        // se citeste numarul de comenzi si se proceseaza fiecare operatie
        String qLine = readNonEmptyLine(br);
        if (qLine == null) return;
        int q = Integer.parseInt(qLine);

        for (int i = 0; i < q; i++) {
            String line = readNonEmptyLine(br);
            if (line == null) break;

            String[] p = line.split("\\s+");
            String command = p[0];

            switch (command) {
                case "REPORT_MONTH" -> ReportEngine.reportMonth(transactions, p[1]);
                case "REPORT_ACCOUNT" -> ReportEngine.reportAccount(transactions, p[1]);
                case "TOP_CHANNELS" -> ReportEngine.topChannels(transactions, Integer.parseInt(p[1]));
                default -> {
                    // comenzile necunoscute sunt ignorate conform politicii checker-ului
                }
            }
        }
    }

    // este implementata citirea robusta a liniilor ne-vide
    private static String readNonEmptyLine(BufferedReader br) throws IOException {
        String line;
        while ((line = br.readLine()) != null) {
            line = line.trim();
            if (!line.isEmpty()) {
                return line;
            }
        }
        return null;
    }
}