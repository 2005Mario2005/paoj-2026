package com.pao.laboratory08.exercise1;

import java.io.*;
import java.util.*;

public class Main {
    private static final String FILE_PATH = "src/com/pao/laboratory08/tests/studenti.txt";

    public static void main(String[] args) {
        List<Student> studenti = incarcăStudenți();

        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextLine()) return;

        String commandLine = sc.nextLine().trim();
        String[] parts = commandLine.split(" ", 2);
        String action = parts[0];

        try {
            switch (action) {
                case "PRINT" -> {
                    studenti.forEach(System.out::println);
                }
                case "SHALLOW" -> {
                    String numeCutat = parts[1];
                    Student original = gasesteStudent(studenti, numeCutat);
                    if (original != null) {
                        Student clona = original.shallowClone();
                        clona.getAdresa().setOras("MODIFICAT");
                        System.out.println("Original: " + original);
                        System.out.println("Clona: " + clona);
                    }
                }
                case "DEEP" -> {
                    String numeCutat = parts[1];
                    Student original = gasesteStudent(studenti, numeCutat);
                    if (original != null) {
                        Student clona = original.deepClone();
                        clona.getAdresa().setOras("MODIFICAT");
                        System.out.println("Original: " + original);
                        System.out.println("Clona: " + clona);
                    }
                }
            }
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
        }
    }

    private static List<Student> incarcăStudenți() {
        List<Student> lista = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] fields = line.split(",");
                if (fields.length == 4) {
                    String nume = fields[0].trim();
                    int varsta = Integer.parseInt(fields[1].trim());
                    String oras = fields[2].trim();
                    String strada = fields[3].trim();
                    lista.add(new Student(nume, varsta, new Adresa(oras, strada)));
                }
            }
        } catch (IOException e) {
            System.err.println("Eroare la citirea fișierului: " + e.getMessage());
        }
        return lista;
    }

    private static Student gasesteStudent(List<Student> lista, String nume) {
        return lista.stream()
                .filter(s -> s.getNume().equalsIgnoreCase(nume))
                .findFirst()
                .orElse(null);
    }
}