package com.pao.laboratory10.exercise1;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Scanner;

// clasa principala cu logica de procesare
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // US locale pt citirea zecimalelor cu punct
        scanner.useLocale(Locale.US);

        LinkedList<Tranzactie> coada = new LinkedList<>();

        // comenzile pana la EOF
        while (scanner.hasNext()) {
            String comanda = scanner.next();

            switch (comanda) {
                case "ENQUEUE":
                    int idEq = scanner.nextInt();
                    double sumaEq = scanner.nextDouble();
                    String dataEq = scanner.next();
                    TipTranzactie tipEq = TipTranzactie.valueOf(scanner.next());
                    // adaug tranzactia la finalul cozii
                    coada.addLast(new Tranzactie(idEq, sumaEq, dataEq, tipEq));
                    break;

                case "DEQUEUE":
                    if (coada.isEmpty()) {
                        System.out.println("Coada goala.");
                    } else {
                        // sterg si afisez primul element
                        System.out.println("Procesat: " + coada.removeFirst());
                    }
                    break;

                case "PUSH":
                    int idPush = scanner.nextInt();
                    double sumaPush = scanner.nextDouble();
                    String dataPush = scanner.next();
                    TipTranzactie tipPush = TipTranzactie.valueOf(scanner.next());
                    // adaug tranzactia la inceput
                    coada.addFirst(new Tranzactie(idPush, sumaPush, dataPush, tipPush));
                    break;

                case "POP":
                    if (coada.isEmpty()) {
                        System.out.println("Coada goala.");
                    } else {
                        // sterg si afisez primul element
                        System.out.println("Extras: " + coada.removeFirst());
                    }
                    break;

                case "REMOVE_DEBIT":
                    int countDebit = 0;
                    Iterator<Tranzactie> itDebit = coada.iterator();
                    // sterg in bloc tipul DEBIT folosind Iterator
                    while (itDebit.hasNext()) {
                        if (itDebit.next().getTip() == TipTranzactie.DEBIT) {
                            itDebit.remove();
                            countDebit++;
                        }
                    }
                    System.out.println("Eliminat " + countDebit + " tranzactii DEBIT.");
                    break;

                case "REMOVE_BELOW":
                    double prag = scanner.nextDouble();
                    int countBelow = 0;
                    Iterator<Tranzactie> itBelow = coada.iterator();
                    // tranzactiile sub prag
                    while (itBelow.hasNext()) {
                        if (itBelow.next().getSuma() < prag) {
                            itBelow.remove();
                            countBelow++;
                        }
                    }
                    // US locale pentru punctul zecimal
                    System.out.printf(Locale.US, "Eliminat %d tranzactii sub %.2f RON.\n", countBelow, prag);
                    break;

                case "PRINT":
                    // toate elementele de sus in jos
                    for (Tranzactie t : coada) {
                        System.out.println(t);
                    }
                    break;

                case "SIZE":
                    // numarul de elemente din coada
                    System.out.println("Dimensiune coada: " + coada.size());
                    break;
            }
        }

        scanner.close();
    }
}