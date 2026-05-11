package com.pao.laboratory11.exercise3;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class CustomCollectors {

    // se defineste metoda care returneaza colectorul custom
    public static Collector<Transaction, ?, Snapshot> toSnapshot(int topN) {
        // clasa interna pentru acumularea starilor intermediare
        class Aggregator {
            Map<String, Long> countryCounts = new HashMap<>();
            Map<String, Long> channelCounts = new HashMap<>();
            BigDecimal total = BigDecimal.ZERO;
            List<Transaction> transactions = new ArrayList<>();

            // se acumuleaza datele din fiecare tranzactie
            void accumulate(Transaction tx) {
                countryCounts.merge(tx.getCountry(), 1L, Long::sum);
                channelCounts.merge(tx.getChannel(), 1L, Long::sum);
                total = total.add(tx.getAmount());
                transactions.add(tx);
            }

            // se combina rezultatele pentru procesare paralela
            Aggregator combine(Aggregator other) {
                other.countryCounts.forEach((k, v) -> countryCounts.merge(k, v, Long::sum));
                other.channelCounts.forEach((k, v) -> channelCounts.merge(k, v, Long::sum));
                total = total.add(other.total);
                transactions.addAll(other.transactions);
                return this;
            }

            // se transforma datele acumulate intr-un obiect imutabil
            Snapshot finish() {
                List<Transaction> top = transactions.stream()
                        .sorted(Comparator.comparing(Transaction::getAmount).reversed())
                        .limit(topN)
                        .collect(Collectors.toList());
                return new Snapshot(countryCounts, channelCounts, total, top);
            }
        }

        return Collector.of(
                Aggregator::new,
                Aggregator::accumulate,
                Aggregator::combine,
                Aggregator::finish
        );
    }
}