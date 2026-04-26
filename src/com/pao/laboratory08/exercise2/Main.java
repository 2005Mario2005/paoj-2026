package com.pao.laboratory08.exercise2;

import com.pao.laboratory08.exercise1.Adresa;
import com.pao.laboratory08.exercise1.Student;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    private static final String INPUT_PATH = "src/com/pao/laboratory08/tests/studenti.txt";
    private static final String OUTPUT_PATH = "C:\\Users\\Mario\\Desktop\\Lab PAO\\repo\\paoj-2026\\src\\com\\pao\\laboratory08\\exercise2\\rezultate.txt";

    public static void main(String[] args) {
        List<Student> totiStudentii = citesteDinFisier();

        Scanner scanner = new Scanner(System.in);
        System.out.print("Introduceți pragul de vârstă: ");
        if (!scanner.hasNextInt()) return;
        int pragVarsta = scanner.nextInt();

        List<Student> studentiFiltrati = totiStudentii.stream()
                .filter(s -> s.getVarsta() >= pragVarsta)
                .collect(Collectors.toList());

        System.out.println("Filtru: varsta >= " + pragVarsta);
        System.out.println("Rezultate: " + studentiFiltrati.size() + " studenti");
        System.out.println();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(OUTPUT_PATH))) {
            for (Student s : studentiFiltrati) {
                String linie = s.toString();

                writer.write(linie);
                writer.newLine();

                System.out.println(linie);
            }
        } catch (IOException e) {
            System.err.println("Eroare la scrierea fișierului: " + e.getMessage());
        }

        System.out.println("\nScris in: " + OUTPUT_PATH);
    }

    private static List<Student> citesteDinFisier() {
        List<Student> lista = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(INPUT_PATH))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    String nume = parts[0].trim();
                    int varsta = Integer.parseInt(parts[1].trim());
                    String oras = parts[2].trim();
                    String strada = parts[3].trim();
                    lista.add(new Student(nume, varsta, new Adresa(oras, strada)));
                }
            }
        } catch (IOException e) {
            System.err.println("Eroare la citirea fișierului: " + e.getMessage());
        }
        return lista;
    }
}