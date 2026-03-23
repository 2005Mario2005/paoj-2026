package com.pao.laboratory05.audit;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        AngajatService service = AngajatService.getInstance();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Gestionare Angajați (cu Audit) =====");
            System.out.println("1. Adaugă angajat");
            System.out.println("2. Listare după salariu");
            System.out.println("3. Caută după departament");
            System.out.println("4. Afișează audit log");
            System.out.println("0. Ieșire");
            System.out.print("Opțiune: ");

            int optiune = Integer.parseInt(scanner.nextLine().trim());

            if (optiune == 1) {
                System.out.print("Nume: ");
                String nume = scanner.nextLine();
                System.out.print("Departament (nume): ");
                String numeDept = scanner.nextLine();
                System.out.print("Departament (locatie): ");
                String locatieDept = scanner.nextLine();
                System.out.print("Salariu: ");
                double salariu = Double.parseDouble(scanner.nextLine().trim());
                Departament departament = new Departament(numeDept, locatieDept);
                Angajat angajat = new Angajat(nume, departament, salariu);
                service.addAngajat(angajat);
            } else if (optiune == 2) {
                service.listBySalary();
            } else if (optiune == 3) {
                System.out.print("Departament: ");
                String numeDept = scanner.nextLine();
                service.findByDepartament(numeDept);
            } else if (optiune == 4) {
                service.printAuditLog();
            } else if (optiune == 0) {
                System.out.println("La revedere!");
                break;
            }
        }

        scanner.close();
    }
}