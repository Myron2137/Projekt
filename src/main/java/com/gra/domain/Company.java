package com.gra.domain;

import com.gra.domain.employee.Employee;
import com.gra.domain.Project;
import java.util.ArrayList;
import java.util.List;

public class Company {

    private String name;
    private double cash;
    private List<Employee> employees;
    private List<Project> projects;
    private int negativeBudgetStreak = 0;

    public Company(String name, double cash) {
        this.name = name;
        this.cash = cash;
        this.employees = new ArrayList<>();
        this.projects = new ArrayList<>();
    }

    public void hireEmployee(Employee employee) {
        this.employees.add(employee);
    }

    public void fireEmployee(int index) {
        if (index >= 0 && index < employees.size()) {
            Employee removed = employees.remove(index);
            System.out.println("Zwolniono: " + removed.getName());
        } else {
            System.out.println("Nieprawidłowy numer pracownika.");
        }
    }

    public void startProject(Project project) {
        this.projects.add(project);
    }

    public void addProject(Project project) {
        projects.add(project);
        System.out.println("Dodano nowy projekt: " + project.getName());
    }

    public void assignEmployeeToProject(int employeeIndex, int projectIndex) {
    if (employeeIndex < 0 || employeeIndex >= employees.size() ||
        projectIndex < 0 || projectIndex >= projects.size()) {
        System.out.println("Nieprawidłowe numery.");
        return;
    }

    Employee emp = employees.get(employeeIndex);
    Project proj = projects.get(projectIndex);

    if (emp.getAssignedProject() != null) {
        System.out.println(emp.getName() + " jest już przypisany do projektu: " 
            + emp.getAssignedProject().getName());
        return;
    }

    proj.addEmployee(emp);
    emp.setAssignedProject(proj);
    System.out.println(emp.getName() + " został przypisany do projektu: " + proj.getName());
}
    public void removeEmployeeFromProject(int employeeIndex, int projectIndex) {
        if (employeeIndex < 0 || employeeIndex >= employees.size() ||
            projectIndex < 0 || projectIndex >= projects.size()) {
            System.out.println("Nieprawidłowe numery.");
            return;
        }

        Employee emp = employees.get(employeeIndex);
        Project proj = projects.get(projectIndex);

        proj.removeEmployee(emp);
}

    public void showCompanyStatus() {
        System.out.println("Status Firmy");
        System.out.println("Nazwa: " + this.name);
        System.out.println("Gotówka: $" + this.cash);
        System.out.println("Pracownicy: " + this.employees.size());
        System.out.println("Projekty: " + this.projects.size());

        for (Project p : this.projects) {
            System.out.println(
                "Projekt: " + p.UzyskajNazwę() +
                " progress: " + p.UzyskajPostęp() + "/" +
                p.UzyskajWymaganąPracę() +
                ", finished: " + p.ZostałUkończony()
            );
        }
    }

    public String getName() {
        return this.name;
    }

    public List<Employee> getEmployees() {
        return this.employees;
    }

    public List<Project> getProjects() {
        return projects;
    }

    public void showDetailedEmployees() {
        System.out.println("\n=== LISTA PRACOWNIKÓW ===");
        if (employees.isEmpty()) {
            System.out.println("Aktualnie nie masz żadnych pracowników.");
            return;
        }
        for (int i = 0; i < employees.size(); i++) {
            Employee e = employees.get(i);
            System.out.println((i + 1) + ". " + e.getName() +
                    " | Typ: " + e.getClass().getSimpleName() +
                    " | Wynagrodzenie: " + e.getSalary() + " PLN");
        }
    }

    public void showDetailedProjects() {
        System.out.println("\n=== PROJEKTY ===");
        if (projects.isEmpty()) {
            System.out.println("Brak projektów.");
            return;
        }
        for (int i = 0; i < projects.size(); i++) {
            Project p = projects.get(i);
            System.out.println((i + 1) + ". " + p.getName());
            System.out.println("   Postęp: " + p.getProgress() + "/" + p.getRequiredWork() +
                    " (" + (int)((double)p.getProgress()/p.getRequiredWork()*100) + "%)");
            System.out.println("   Status: " + (p.isCompleted() ? "UKOŃCZONY" :
                    (p.isPaused() ? "WSTRZYMANY" : "W TRAKCIE")));
            System.out.println("   Pracownicy w zespole: " + p.getTeam().size());
            System.out.println("-------------------");
        }
    }
    public void paySalaries() {
        double totalSalaries = 0;
        for (Employee e : employees) {
            totalSalaries += e.getSalary();
        }

        this.cash -= totalSalaries;

        if (this.cash < 0) {
            negativeBudgetStreak++;
        } else {
            negativeBudgetStreak = 0;
        }
    }

    public boolean isBankrupt() {
        return negativeBudgetStreak >= 3;
    }

    public double getCash() {
        return cash;
    }
    public void addCash(double amount) {
    this.cash += amount;
    }

    //===================ZWALNIANIE PRACOWNIKÓW Z PROJEKTU===================
    public void checkAndFireUnmotivatedEmployees() {
    employees.removeIf(e -> {
        if (e.getMotivation() == 0) {
            System.out.println(">>> " + e.getName() + " zwolnił się z firmy!");
            return true;
        }
        return false;
    });
    }
    public void deductCash(double amount) {
        this.cash -= amount;
    }



}