package com.pao.laboratory09.exercise1;

import java.io.*;
import java.util.*;

public class Main {
    private static final String OUTPUT_FILE = "output/lab09_ex1.ser";

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        // Forțăm citirea zecimalelor cu punct
        scanner.useLocale(Locale.US);

        // Verificăm dacă există date de intrare
        if (!scanner.hasNextInt()) {
            scanner.close();
            return;
        }

        int n = scanner.nextInt();
        List<Tranzactie> tranzactii = new ArrayList<>();

        // citirea datelor și setarea câmpului note
        for (int i = 0; i < n; i++) {
            int id = scanner.nextInt();
            double suma = scanner.nextDouble();
            String data = scanner.next();
            String contSursa = scanner.next();
            String contDestinatie = scanner.next();
            TipTranzactie tip = TipTranzactie.valueOf(scanner.next());

            Tranzactie t = new Tranzactie(id, suma, data, contSursa, contDestinatie, tip);
            t.setNote("procesat");
            tranzactii.add(t);
        }

        // directorul "output" există înainte de a scrie fișierul
        File file = new File(OUTPUT_FILE);
        File parentDir = file.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            parentDir.mkdirs();
        }

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(tranzactii);
        }

        List<Tranzactie> tranzactiiDeserializate = new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            @SuppressWarnings("unchecked")
            List<Tranzactie> lista = (List<Tranzactie>) ois.readObject();
            tranzactiiDeserializate = lista;
        }

        while (scanner.hasNext()) {
            String comanda = scanner.next();

            switch (comanda) {
                case "LIST":
                    for (Tranzactie t : tranzactiiDeserializate) {
                        System.out.println(t);
                    }
                    break;

                case "FILTER":
                    String prefixLuna = scanner.next();
                    boolean gasitFiltru = false;
                    for (Tranzactie t : tranzactiiDeserializate) {
                        if (t.getData().startsWith(prefixLuna)) {
                            System.out.println(t);
                            gasitFiltru = true;
                        }
                    }
                    if (!gasitFiltru) {
                        System.out.println("Niciun rezultat.");
                    }
                    break;

                case "NOTE":
                    int idCautat = scanner.nextInt();
                    boolean gasitNota = false;
                    for (Tranzactie t : tranzactiiDeserializate) {
                        if (t.getId() == idCautat) {
                            System.out.println("NOTE[" + idCautat + "]: " + t.getNote());
                            gasitNota = true;
                            break;
                        }
                    }
                    if (!gasitNota) {
                        System.out.println("NOTE[" + idCautat + "]: not found");
                    }
                    break;
            }
        }

        scanner.close();
    }
}