package com.pao.laboratory11.exercise3;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        // se genereaza date de test pentru demonstratie
        List<Transaction> data = List.of(
                new Transaction(1, new BigDecimal("1500.00"), LocalDate.now(), "RO", "WEB"),
                new Transaction(2, new BigDecimal("2500.00"), LocalDate.now(), "US", "APP"),
                new Transaction(3, new BigDecimal("500.00"), LocalDate.now(), "RO", "POS"),
                new Transaction(4, new BigDecimal("3000.00"), LocalDate.now(), "UK", "CRYPTO"),
                new Transaction(5, new BigDecimal("1200.00"), LocalDate.now(), "US", "WEB")
        );

        // se colecteaza datele intr-un snapshot imutabil
        Snapshot snap = data.stream().collect(CustomCollectors.toSnapshot(3));

        System.out.println("--- DEMO SNAPSHOT ANALITIC ---");

        // interogarea 1: afisarea tranzactiilor de top dupa suma
        System.out.println("\n1. Top 3 tranzactii:");
        snap.getTopTransactions().forEach(System.out::println);

        // interogarea 2: distributia tranzactiilor pe tari (ordonat descrescator)
        System.out.println("\n2. Nr. tranzactii pe tari:");
        snap.getCountByCountry().entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue(Comparator.reverseOrder()))
                .forEach(e -> System.out.println(e.getKey() + ": " + e.getValue()));

        // interogarea 3: totalul sumelor si statistica pe canale
        System.out.println("\n3. Suma totala: " + snap.getTotalAmount());
        System.out.println("Canale utilizate:");
        snap.getCountByChannel().forEach((canal, nr) ->
                System.out.println(" - " + canal + " (" + nr + " utilizari)"));
    }
}