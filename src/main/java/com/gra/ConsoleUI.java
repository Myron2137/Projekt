package com.gra;

import com.gra.domain.Company;
import java.util.Scanner;
import com.gra.domain.employee.Employee;

public class ConsoleUI {

    private final Scanner scanner = new Scanner(System.in);

    public void showTurnHeader(int turn) {
        System.out.println("\n=== Tura " + turn + " ===");
    }

    // === GŁÓWNE MENU ===
    public void showMainMenu() {
        System.out.println("\n=== MENU GŁÓWNE ===");
        System.out.println("1. Status Firmy");
        System.out.println("2. Rozpocznij planowane projekty");
        System.out.println("3. Pracuj nad projektami");
        System.out.println("4. Następna tura");
        System.out.println("5. Wyjdź z gry");
    }

    // === PODMENU STATUS FIRMY ===
    public void showCompanyStatusMenu() {
        System.out.println("\n=== STATUS FIRMY ===");
        System.out.println("1. Podstawowy status");
        System.out.println("2. Zarządzanie pracownikami");
        System.out.println("3. Zarządzanie projektami");
        System.out.println("0. Powrót do menu głównego");
    }
    // === MENU ZARZĄDZANIA PRACOWNIKAMI ===
    public void showEmployeeManagementMenu(Company company) {
        System.out.println("\n=== ZARZĄDZANIE PRACOWNIKAMI ===");
        company.showDetailedEmployees();
        System.out.println("\n1. Zatrudnij nowego pracownika");
        System.out.println("2. Zwolnij pracownika");
        System.out.println("3. Przypisz pracownika do projektu");
        System.out.println("4. Usuń pracownika z projektu");
        System.out.println("0. Powrót");
    }

    // === MENU ZARZĄDZANIA PROJEKTAMI ===
    public void showProjectManagementMenu(Company company) {
        System.out.println("\n=== ZARZĄDZANIE PROJEKTAMI ===");
        company.showDetailedProjects();
        System.out.println("\n1. Dodaj nowy projekt");
        System.out.println("2. Wstrzymaj / Wznów projekt");
        System.out.println("3. Przypisz pracownika do projektu");
        System.out.println("4. Usuń pracownika z projektu");
        System.out.println("0. Powrót");
    }
    // MENU GAME OVER
    public void showGameOver(Company company) {
        System.out.println("\n");
        System.out.println("GAME OVER");
        System.out.println("Firma zbankrutowała!");
    }
    public void showCompanyStatus(Company company) {
        company.showCompanyStatus();
    }

    public void showDetailedEmployees(Company company) {
        company.showDetailedEmployees();
    }

    public void showDetailedProjects(Company company) {
        company.showDetailedProjects();
    }

    public int readMenuChoice() {
        System.out.print("Twój wybór: ");
        while (!scanner.hasNextInt()) {
            scanner.nextLine();
            System.out.print("Podaj liczbę: ");
        }
        int choice = scanner.nextInt();
        scanner.nextLine();
        return choice;
    }

    public void showMessage(String message) {
        System.out.println(message);
    }
        public void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}