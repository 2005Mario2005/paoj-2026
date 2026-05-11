package com.pao.laboratory11.exercise1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        // se configureaza citirea si stocarea datelor
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);
        if (!sc.hasNextInt()) return;

        int n = sc.nextInt();
        List<Transaction> all = new ArrayList<>();
        Map<Integer, Transaction> byId = new HashMap<>();

        for (int i = 0; i < n; i++) {
            Transaction tx = new Transaction(
                    sc.nextInt(), sc.nextDouble(), sc.next(), sc.next(), sc.next()
            );
            all.add(tx);
            byId.put(tx.getId(), tx);
        }

        if (!sc.hasNextInt()) return;
        int q = sc.nextInt();

        // se proceseaza comenzile folosind metodele din RiskEngine
        for (int i = 0; i < q; i++) {
            String op = sc.next();
            switch (op) {
                case "CHECK" -> {
                    int id = sc.nextInt();
                    Transaction tx = byId.get(id);
                    if (tx == null) {
                        System.out.println("CHECK " + id + " => NOT_FOUND");
                    } else {
                        int score = RiskEngine.riskScore(tx);
                        System.out.println("CHECK " + id + " => " + RiskEngine.verdict(score) + " score=" + score);
                    }
                }
                case "LIST_FLAGGED" -> {
                    // se aplica filtrarea prin predicatul isFlagged si sortarea specifica
                    List<Transaction> flagged = all.stream()
                            .filter(RiskEngine.isFlagged)
                            .sorted(RiskEngine.BY_RISK_DESC_THEN_ID_ASC)
                            .collect(Collectors.toList());

                    if (flagged.isEmpty()) {
                        System.out.println("NONE");
                    } else {
                        flagged.forEach(t -> System.out.println("[" + t.getId() + "] FLAG score=" + RiskEngine.riskScore(t)));
                    }
                }
                case "TOP_RISK" -> {
                    int k = sc.nextInt();
                    all.stream()
                            .sorted(RiskEngine.BY_RISK_DESC_THEN_ID_ASC)
                            .limit(k)
                            .forEach(t -> {
                                int score = RiskEngine.riskScore(t);
                                System.out.println("[" + t.getId() + "] " + RiskEngine.verdict(score) + " score=" + score);
                            });
                }
                default -> System.out.println("ERR UNKNOWN_COMMAND");
            }
        }
        sc.close();
    }
}