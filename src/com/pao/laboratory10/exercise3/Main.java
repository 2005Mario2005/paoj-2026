package com.pao.laboratory10.exercise3;

import java.util.*;
import java.util.stream.Collectors;

// clasa principala pentru testarea operatiilor stream
public class Main {
    public static void main(String[] args) {
        // initializare lista hardcodata cu 10 tranzactii din 3 luni distincte
        List<Tranzactie> tranzactii = Arrays.asList(
                new Tranzactie(1, 1500.00, "2024-01-10", TipTranzactie.CREDIT, "RO01BTRL"),
                new Tranzactie(2, 250.50, "2024-01-15", TipTranzactie.DEBIT, "RO02BCR"),
                new Tranzactie(3, 400.00, "2024-01-22", TipTranzactie.DEBIT, "RO03BRD"),
                new Tranzactie(4, 2000.00, "2024-02-05", TipTranzactie.CREDIT, "RO01BTRL"),
                new Tranzactie(5, 50.00, "2024-02-14", TipTranzactie.DEBIT, "RO04ING"),
                new Tranzactie(6, 120.00, "2024-02-28", TipTranzactie.DEBIT, "RO02BCR"),
                new Tranzactie(7, 3000.00, "2024-03-01", TipTranzactie.CREDIT, "RO05UNI"),
                new Tranzactie(8, 80.00, "2024-03-10", TipTranzactie.DEBIT, "RO04ING"),
                new Tranzactie(9, 450.00, "2024-03-15", TipTranzactie.CREDIT, "RO03BRD"),
                new Tranzactie(10, 15.00, "2024-03-25", TipTranzactie.DEBIT, "RO01BTRL")
        );

        // 1. filtrare tranzactii de tip credit
        System.out.println("--- 1. Operatie filter(tip == CREDIT) ---");
        tranzactii.stream()
                .filter(t -> t.getTip() == TipTranzactie.CREDIT)
                .forEach(System.out::println);

        // 2. agregare numerica pentru suma totala
        System.out.println("\n--- 2. Operatie mapToDouble(suma).sum() ---");
        double totalProcesat = tranzactii.stream()
                .mapToDouble(Tranzactie::getSuma)
                .sum();
        System.out.printf(Locale.US, "Total procesat: %.2f RON\n", totalProcesat);

        // 3. grupare pe luna si sumare valori
        System.out.println("\n--- 3. Operatie groupingBy + summingDouble ---");
        Map<String, Double> sumePerLuna = tranzactii.stream()
                .collect(Collectors.groupingBy(
                        t -> t.getData().substring(0, 7),
                        TreeMap::new,
                        Collectors.summingDouble(Tranzactie::getSuma)
                ));
        sumePerLuna.forEach((luna, suma) ->
                System.out.printf(Locale.US, "Per luna: %s: %.2f RON\n", luna, suma)
        );

        // 4. sortare descrescatoare si trunchiere
        System.out.println("\n--- 4. Operatie sorted(reversed).limit(3) ---");
        System.out.println("Top 3 tranzactii:");
        tranzactii.stream()
                .sorted(Comparator.comparingDouble(Tranzactie::getSuma).reversed())
                .limit(3)
                .forEach(System.out::println);

        // 5. extractie conturi si deduplicare
        System.out.println("\n--- 5. Operatie map().distinct().collect() ---");
        List<String> conturiUnice = tranzactii.stream()
                .map(Tranzactie::getContSursa)
                .distinct()
                .collect(Collectors.toList());
        System.out.println("Conturi sursa unice: " + conturiUnice);

        // 6. calcul medie per tranzactie
        System.out.println("\n--- 6. Operatie mapToDouble().average() ---");
        double medie = tranzactii.stream()
                .mapToDouble(Tranzactie::getSuma)
                .average()
                .orElse(0.0);
        System.out.printf(Locale.US, "Suma medie: %.2f RON\n", medie);

        // 7. grupare finala pentru extras
        System.out.println("\n--- 7. Operatie groupingBy(luna) cu format extras ---");
        Map<String, List<Tranzactie>> extrase = tranzactii.stream()
                .collect(Collectors.groupingBy(
                        t -> t.getData().substring(0, 7),
                        TreeMap::new,
                        Collectors.toList()
                ));
        extrase.forEach((luna, lista) -> {
            double sumaLuna = lista.stream().mapToDouble(Tranzactie::getSuma).sum();
            System.out.printf(Locale.US, "EXTRAS DE CONT - %s: %d tranzactii, total: %.2f RON\n",
                    luna, lista.size(), sumaLuna);
        });
    }
}