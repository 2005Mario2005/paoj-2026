package com.pao.laboratory11.exercise1;

import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;

public class RiskEngine {

    // se definesc constantele cerute de enunt
    private static final Set<String> HIGH_RISK_COUNTRIES = Set.of("RU", "NG", "IR", "KP", "SY");
    private static final Map<String, Integer> CHANNEL_SCORE = Map.of(
            "WEB", 15, "APP", 10, "CRYPTO", 30, "POS", 5, "ATM", 0
    );
    private static final int FLAG_THRESHOLD = 60;

    // sunt create predicatele elementare conform partii a
    public static final Predicate<Transaction> amountOverThreshold = tx -> tx.getAmount() >= 1000;
    public static final Predicate<Transaction> countryInRisk = tx -> HIGH_RISK_COUNTRIES.contains(tx.getCountry());
    public static final Predicate<Transaction> channelSuspicious = tx -> Set.of("WEB", "APP", "CRYPTO").contains(tx.getChannel());

    // este creat predicatul compus demonstrativ si cel de evaluare stricta a scorului
    public static final Predicate<Transaction> flaggedRule = amountOverThreshold.or(countryInRisk).or(channelSuspicious);
    public static final Predicate<Transaction> isFlagged = tx -> riskScore(tx) >= FLAG_THRESHOLD;

    // se calculeaza scorul total pe baza cerintelor
    public static int riskScore(Transaction tx) {
        int score = 0;
        double amount = tx.getAmount();

        if (amount >= 5000) {
            score += 70;
        } else if (amount >= 1000) {
            score += 40;
        } else if (amount >= 500) {
            score += 20;
        }

        if (amount <= 100) {
            score += 5;
        }

        if (countryInRisk.test(tx)) {
            score += 25;
        }

        score += CHANNEL_SCORE.getOrDefault(tx.getChannel(), 0);

        return score;
    }

    // este generat verdictul text
    public static String verdict(int score) {
        return score >= FLAG_THRESHOLD ? "FLAG" : "ALLOW";
    }

    // se instantiaza comparatorul reutilizabil
    public static final Comparator<Transaction> BY_RISK_DESC_THEN_ID_ASC =
            Comparator.comparingInt(RiskEngine::riskScore).reversed()
                    .thenComparingInt(Transaction::getId);
}