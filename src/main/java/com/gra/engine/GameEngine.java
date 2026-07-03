package com.gra.engine;

import com.gra.domain.Company;
import com.gra.ConsoleUI;
import com.gra.domain.Project;
import com.gra.domain.employee.Employee;
import com.gra.urlop.Urlop;
import com.gra.event.Podwyżka;
import java.util.Scanner;


public class GameEngine {

    private Company company;
    private ConsoleUI ui;
    private boolean running = true;
    private int turn = 1;
    private boolean workedThisTurn = false;

    public GameEngine(Company company, ConsoleUI ui) {
        this.company = company;
        this.ui = ui;
    }
    //MENU POCZĄTKOWE
    public void start() {
        while (running) {
            ui.clearScreen();
            ui.showTurnHeader(turn);
            ui.showCompanyStatus(company);
            ui.showMainMenu();

            int choice = ui.readMenuChoice();
            handleChoice(choice);
        }
    }

    private void handleChoice(int choice) {
        switch (choice) {
            case 1 -> companyStatusSubmenu();
            case 2 -> startPlannedProjects();
            case 3 -> workOnProjects();
            case 4 -> nextTurn();
            case 5 -> running = false;
            default -> ui.showMessage("Nieprawidłowy wybór!");
        }
    }
//SUBMENU STATUSU FIRMY
    private void companyStatusSubmenu() {
        boolean inStatusMenu = true;
        while (inStatusMenu) {
            ui.clearScreen();
            ui.showCompanyStatusMenu();
            int subChoice = ui.readMenuChoice();

            switch (subChoice) {
                case 1 -> ui.showCompanyStatus(company);
                case 2 -> employeeManagementSubmenu();
                case 3 -> projectManagementSubmenu();
                case 0 -> inStatusMenu = false;
                default -> ui.showMessage("Nieprawidłowy wybór!");
            }
        }
    }
//Logika pracy nad projektami w turze
    private void workOnProjects() {
        if (workedThisTurn) {
            ui.showMessage("Już pracowano nad projektami w tej turze!");
            return;
        }

        boolean anyWork = false;
        for (Project project : company.getProjects()) {
            if (!project.isCompleted()) {
                project.workOneTurn();
                anyWork = true;
            }
        }

        if (anyWork) {
            ui.showMessage("Pracowano nad aktywnymi projektami.");
            workedThisTurn = true;
        } else {
            ui.showMessage("Brak aktywnych projektów do pracy.");
        }
    }
//Logika przechodzenia do następnej tury
    private void nextTurn() {
        company.paySalaries();
        company.checkAndFireUnmotivatedEmployees();

        com.gra.urlop.Urlop.tryTriggerEvent(company);
        com.gra.event.Podwyżka.tryTriggerEvent(company, ui);

        if (company.isBankrupt()) {
            ui.showGameOver(company);
            running = false;
            return;
        }

        advanceTurn();
        turn++;
        workedThisTurn = false;
        ui.showMessage("=== Przechodzimy do następnej tury ===");
    }

    private void advanceTurn() {
        if (allProjectsCompleted()) {
            ui.showMessage("Wszystkie projekty ukończone! Gratulacje!");
            running = false;
        }
    }

    private boolean allProjectsCompleted() {
        if (company.getProjects().isEmpty()) return false;
        for (Project project : company.getProjects()) {
            if (!project.isCompleted()) {
                return false;
            }
        }
        return true;
    }

    private void startPlannedProjects() {
        ui.showMessage("Wszystkie planowane projekty zostały rozpoczęte.");
    }

    private void toggleProjectWork() {
        var projects = company.getProjects();
        if (projects.isEmpty()) {
            ui.showMessage("Brak projektów do zarządzania.");
            return;
        }
    }
    // ==================== ZARZĄDZANIE PRACOWNIKAMI ====================
    private void employeeManagementSubmenu() {
        boolean inMenu = true;
        while (inMenu) {
            ui.clearScreen();
            ui.showEmployeeManagementMenu(company);
            int choice = ui.readMenuChoice();

            switch (choice) {
                case 1 -> hireNewEmployee();
                case 2 -> fireEmployee();
                case 3 -> assignEmployeeToProject();
                case 4 -> removeEmployeeFromProject();
                case 0 -> inMenu = false;
                default -> ui.showMessage("Nieprawidłowy wybór!");
            }
        }
    }
//zatrudnianie pracowników
    private void hireNewEmployee() {
        System.out.print("Podaj imię pracownika: ");
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();

        System.out.print("Wynagrodzenie: ");
        int salary = sc.nextInt();

        System.out.println("Wybierz typ pracownika:");
        System.out.println("1. Developer");
        System.out.println("2. Tester");
        System.out.println("3. Manager");

        int type = sc.nextInt();

        Employee newEmployee = null;
        switch (type) {
            case 1 -> newEmployee = new com.gra.domain.employee.Developer(name, 5, salary);
            case 2 -> newEmployee = new com.gra.domain.employee.Tester(name, 5, salary);
            case 3 -> newEmployee = new com.gra.domain.employee.Manager(name, 5, salary);
            default -> {
                System.out.println("Nieprawidłowy typ. Zatrudniono Developera.");
                newEmployee = new com.gra.domain.employee.Developer(name, 5, salary);
            }
        }

        company.hireEmployee(newEmployee);
        ui.showMessage("Zatrudniono: " + name);
    }
//zwalnianie pracowników
    private void fireEmployee() {
        company.showDetailedEmployees();
        System.out.print("Podaj numer pracownika do zwolnienia: ");
        Scanner sc = new Scanner(System.in);
        int index = sc.nextInt() - 1;
        company.fireEmployee(index);
    }

    // ==================== ZARZĄDZANIE PROJEKTAMI ====================
    private void projectManagementSubmenu() {
        boolean inMenu = true;
        while (inMenu) {
            ui.clearScreen();
            ui.showProjectManagementMenu(company);
            int choice = ui.readMenuChoice();

            switch (choice) {
                case 1 -> addNewProject();
                case 2 -> toggleProjectPauseFromMenu();
                case 3 -> assignEmployeeToProject();
                case 4 -> removeEmployeeFromProject();
                case 0 -> inMenu = false;
                default -> ui.showMessage("Nieprawidłowy wybór!");
            }
        }
    }
//dodawanie nowych projektów
    private void addNewProject() {
        System.out.print("Nazwa projektu: ");
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();

        System.out.print("Wymagana praca (punkty): ");
        int required = sc.nextInt();

        System.out.print("Nagroda za ukończenie (PLN): ");
        int reward = sc.nextInt();

        Project newProject = new Project(name, required, reward);
        company.addProject(newProject);
    }
//wstrzymywanie projektów
    private void toggleProjectPauseFromMenu() {
        var projects = company.getProjects();
        if (projects.isEmpty()) {
            ui.showMessage("Brak projektów.");
            return;
        }

        for (int i = 0; i < projects.size(); i++) {
            Project p = projects.get(i);
            String status = p.isCompleted() ? "UKOŃCZONY" : (p.isPaused() ? "WSTRZYMANY" : "W TRAKCIE");
            ui.showMessage((i + 1) + ". " + p.getName() + " [" + status + "]");
        }

        System.out.print("Wybierz numer projektu (0 = anuluj): ");
        Scanner sc = new Scanner(System.in);
        int choice = sc.nextInt() - 1;

        if (choice < 0 || choice >= projects.size()) return;

        Project selected = projects.get(choice);
        if (selected.isPaused()) {
            selected.resume();
            ui.showMessage("Projekt wznowiony.");
        } else {
            selected.pause();
            ui.showMessage("Projekt wstrzymany.");
        }
    }
//dodawanie i usuwanie pracowników z projektów
    private void assignEmployeeToProject() {
        company.showDetailedEmployees();
        System.out.print("Podaj numer pracownika: ");
        Scanner sc = new Scanner(System.in);
        int empIndex = sc.nextInt() - 1;

        company.showDetailedProjects();
        System.out.print("Podaj numer projektu: ");
        int projIndex = sc.nextInt() - 1;

        company.assignEmployeeToProject(empIndex, projIndex);
    }

    private void removeEmployeeFromProject() {
        company.showDetailedProjects();

        if (company.getProjects().isEmpty()) {
            ui.showMessage("Nie ma żadnych projektów.");
            return;
        }

        System.out.print("\nPodaj numer projektu, z którego chcesz usunąć pracownika: ");
        Scanner scanner = new Scanner(System.in);
        int projectIndex = scanner.nextInt() - 1;

        if (projectIndex < 0 || projectIndex >= company.getProjects().size()) {
            ui.showMessage("Nieprawidłowy numer projektu.");
            return;
        }

        Project selectedProject = company.getProjects().get(projectIndex);

        if (selectedProject.getTeam().isEmpty()) {
            ui.showMessage("Ten projekt nie ma przypisanych pracowników.");
            return;
        }

        System.out.println("\nPracownicy w projekcie \"" + selectedProject.getName() + "\":");
        var team = selectedProject.getTeam();

        for (int i = 0; i < team.size(); i++) {
            System.out.println((i + 1) + ". " + team.get(i).getName());
        }

        System.out.print("\nPodaj numer pracownika, którego chcesz usunąć: ");
        int employeeIndex = scanner.nextInt() - 1;

        if (employeeIndex < 0 || employeeIndex >= team.size()) {
            ui.showMessage("Nieprawidłowy numer pracownika.");
            return;
        }

        Employee employeeToRemove = team.get(employeeIndex);
        selectedProject.removeEmployee(employeeToRemove);
    }
}