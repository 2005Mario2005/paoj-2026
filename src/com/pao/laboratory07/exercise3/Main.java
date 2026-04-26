package com.pao.laboratory07.exercise3;

import com.pao.laboratory07.exercise3.exceptions.InvalidCommandInputException;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Comanda> comenzi = new ArrayList<>();

        if (!sc.hasNextInt()) return;
        int n = Integer.parseInt(sc.nextLine().trim());

        for (int i = 0; i < n; i++) {
            try {
                String line = sc.nextLine().trim();
                String[] tokens = line.split(" ");
                if (tokens.length < 2) throw new InvalidCommandInputException("Input prea scurt");

                String tip = tokens[0];
                switch (tip) {
                    case "STANDARD" -> {
                        double pret = Double.parseDouble(tokens[2]);
                        String client = tokens[3];
                        comenzi.add(new ComandaStandard(tokens[1], pret, client));
                    }
                    case "DISCOUNTED" -> {
                        double pret = Double.parseDouble(tokens[2]);
                        int discount = Integer.parseInt(tokens[3]);
                        String client = tokens[4];
                        comenzi.add(new ComandaRedusa(tokens[1], pret, discount, client));
                    }
                    case "GIFT" -> {
                        String client = tokens[2];
                        comenzi.add(new ComandaGratuita(tokens[1], client));
                    }
                    default -> throw new InvalidCommandInputException("Tip comanda invalid: " + tip);
                }
            } catch (Exception e) {
                System.out.println("Eroare la citire: " + e.getMessage());
            }
        }

        comenzi.forEach(c -> System.out.println(c.descriere()));

        while (sc.hasNext()) {
            String commandLine = sc.nextLine().trim();
            if (commandLine.isEmpty()) continue;
            String[] cmdTokens = commandLine.split(" ");
            String action = cmdTokens[0];

            if (action.equals("QUIT")) break;

            switch (action) {
                case "STATS" -> {
                    System.out.println("\n--- STATS ---");
                    Map<String, Double> medii = comenzi.stream()
                            .collect(Collectors.groupingBy(
                                    c -> c.getClass().getSimpleName().replace("Comanda", "").toUpperCase(),
                                    Collectors.averagingDouble(Comanda::pretFinal)
                            ));

                    List.of("STANDARD", "REDUSA", "GRATUITA").forEach(tip -> {
                        if (medii.containsKey(tip)) {
                            String tipAfisat = tip.equals("REDUSA") ? "DISCOUNTED" : (tip.equals("GRATUITA") ? "GIFT" : tip);
                            System.out.printf("%s: medie = %.2f lei\n", tipAfisat, medii.get(tip));
                        }
                    });
                }
                case "FILTER" -> {
                    double threshold = Double.parseDouble(cmdTokens[1]);
                    System.out.printf("\n--- FILTER (>= %.2f) ---\n", threshold);
                    comenzi.stream()
                            .filter(c -> c.pretFinal() >= threshold)
                            .forEach(c -> {
                                String tip = c.getClass().getSimpleName().replace("Comanda", "").toUpperCase();
                                if(tip.equals("REDUSA")) tip = "DISCOUNTED";
                                if(tip.equals("GRATUITA")) tip = "GIFT";
                                System.out.printf("%s: %s, pret: %.2f lei - client: %s\n", tip, c.nume, c.pretFinal(), c.client);
                            });
                }
                case "SORT" -> {
                    System.out.println("\n--- SORT (by client, then by pret) ---");
                    comenzi.stream()
                            .sorted(Comparator.comparing(Comanda::getClient)
                                    .thenComparing(Comanda::pretFinal))
                            .forEach(c -> {
                                String pretStr = c instanceof ComandaGratuita ? "gratuit" : String.format("pret: %.2f lei", c.pretFinal());
                                String tip = c.getClass().getSimpleName().replace("Comanda", "").toUpperCase();
                                if(tip.equals("REDUSA")) tip = "DISCOUNTED";
                                if(tip.equals("GRATUITA")) tip = "GIFT";
                                System.out.printf("%s: %s, %s - client: %s\n", tip, c.nume, pretStr, c.client);
                            });
                }
                case "SPECIAL" -> {
                    System.out.println("\n--- SPECIAL (discount > 15%) ---");
                    comenzi.stream()
                            .filter(c -> c instanceof ComandaRedusa && ((ComandaRedusa) c).getDiscountProcent() > 15)
                            .forEach(c -> System.out.println(c.descriere()));
                }
            }
        }
    }
}