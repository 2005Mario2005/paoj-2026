package com.pao.laboratory10.exercise2;

import com.pao.laboratory10.exercise1.TipTranzactie;
import com.pao.laboratory10.exercise1.Tranzactie;

import java.util.*;

// clasa principala pentru deduplicare si rapoarte
public class Main {
    public static void main(String[] args) {
        // initializare scanner cu setare de localizare US
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        // citire numar total de tranzactii
        int n = scanner.nextInt();
        List<Tranzactie> lista = new ArrayList<>();

        // populare lista initiala
        for (int i = 0; i < n; i++) {
            int id = scanner.nextInt();
            double suma = scanner.nextDouble();
            String data = scanner.next();
            TipTranzactie tip = TipTranzactie.valueOf(scanner.next());
            lista.add(new Tranzactie(id, suma, data, tip));
        }

        // Procesare comenzi
        while (scanner.hasNext()) {
            String comanda = scanner.next();

            switch (comanda) {
                case "UNIQUE_IDS":
                    // extragere ID-uri unice cu pastrarea ordinii inserarii
                    Set<Integer> uniqueIds = new LinkedHashSet<>();
                    for (Tranzactie t : lista) {
                        uniqueIds.add(t.getId());
                    }
                    System.out.println("IDs unice (" + uniqueIds.size() + "): " + uniqueIds);
                    break;

                case "MONTHLY_REPORT":
                    // agregare sume pe luni si tipuri de tranzactii
                    Map<String, double[]> raport = new TreeMap<>();
                    for (Tranzactie t : lista) {
                        String luna = t.getData().substring(0, 7);
                        raport.putIfAbsent(luna, new double[]{0.0, 0.0});

                        if (t.getTip() == TipTranzactie.CREDIT) {
                            raport.get(luna)[0] += t.getSuma();
                        } else {
                            raport.get(luna)[1] += t.getSuma();
                        }
                    }

                    // afisare raport sortat cronologic
                    for (Map.Entry<String, double[]> entry : raport.entrySet()) {
                        System.out.printf(Locale.US, "%s: CREDIT %.2f RON, DEBIT %.2f RON\n",
                                entry.getKey(), entry.getValue()[0], entry.getValue()[1]);
                    }
                    break;

                case "TOP":
                    // generare top n tranzactii dupa suma
                    int nTop = scanner.nextInt();
                    List<Tranzactie> copie = new ArrayList<>(lista);
                    copie.sort(Comparator.comparingDouble(Tranzactie::getSuma).reversed());

                    System.out.println("Top " + nTop + ":");
                    List<Tranzactie> sublista = copie.subList(0, Math.min(nTop, copie.size()));
                    for (Tranzactie t : sublista) {
                        System.out.println(t);
                    }
                    break;

                case "SORT_ASC":
                    // sortare crescatoare a listei interne
                    lista.sort(Comparator.comparingDouble(Tranzactie::getSuma));
                    for (Tranzactie t : lista) {
                        System.out.println(t);
                    }
                    break;

                case "SORT_DESC":
                    // sortare descrescatoare a listei interne
                    lista.sort(Comparator.comparingDouble(Tranzactie::getSuma).reversed());
                    for (Tranzactie t : lista) {
                        System.out.println(t);
                    }
                    break;

                case "REVERSE":
                    // inversare elemente in lista interna
                    Collections.reverse(lista);
                    for (Tranzactie t : lista) {
                        System.out.println(t);
                    }
                    break;

                case "MIN_MAX":
                    // cautare si afisare extreme
                    Tranzactie min = Collections.min(lista, Comparator.comparingDouble(Tranzactie::getSuma));
                    Tranzactie max = Collections.max(lista, Comparator.comparingDouble(Tranzactie::getSuma));
                    System.out.println("MIN: " + min);
                    System.out.println("MAX: " + max);
                    break;

                case "CME_DEMO":
                    // demonstratie exceptie concurenta la modificare in iteratie
                    try {
                        for (Tranzactie t : lista) {
                            lista.remove(t);
                        }
                    } catch (ConcurrentModificationException e) {
                        System.out.println("ConcurrentModificationException prins: modificare in iteratie detectata.");
                    }
                    break;
            }
        }

        // inchidere resurse
        scanner.close();
    }
}