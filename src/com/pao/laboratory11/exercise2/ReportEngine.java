package com.pao.laboratory11.exercise2;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

public class ReportEngine {

    // se calculeaza sumele si numarul de tranzactii pentru o luna specifica
    public static void reportMonth(List<AccountTransaction> txs, String month) {
        double total = txs.stream()
                .filter(tx -> tx.getDate().startsWith(month))
                .mapToDouble(AccountTransaction::getAmount)
                .sum();

        long count = txs.stream()
                .filter(tx -> tx.getDate().startsWith(month))
                .count();

        System.out.printf(Locale.US, "MONTH %s total=%.2f count=%d%n", month, total, count);
    }

    // se realizeaza filtrarea si agregarea datelor pentru un cont specific
    public static void reportAccount(List<AccountTransaction> txs, String accountId) {
        double total = txs.stream()
                .filter(tx -> tx.getAccountId().equals(accountId))
                .mapToDouble(AccountTransaction::getAmount)
                .sum();

        long count = txs.stream()
                .filter(tx -> tx.getAccountId().equals(accountId))
                .count();

        System.out.printf(Locale.US, "ACCOUNT %s total=%.2f count=%d%n", accountId, total, count);
    }

    // se genereaza clasamentul canalelor folosind groupingBy si sortare determinista
    public static void topChannels(List<AccountTransaction> txs, int k) {
        if (txs.isEmpty()) {
            System.out.println("NONE");
            return;
        }

        Map<String, Long> counts = txs.stream()
                .collect(Collectors.groupingBy(AccountTransaction::getChannel, Collectors.counting()));

        counts.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue(Comparator.reverseOrder())
                        .thenComparing(Map.Entry.comparingByKey()))
                .limit(k)
                .forEach(e -> System.out.println(e.getKey() + " " + e.getValue()));
    }
}