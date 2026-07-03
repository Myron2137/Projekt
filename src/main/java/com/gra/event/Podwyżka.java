package com.gra.event;

import com.gra.domain.Company;
import com.gra.domain.employee.Employee;
import com.gra.ConsoleUI;
import java.util.Random;
import java.util.Scanner;

public class Podwyżka {

    private static final Random random = new Random();

    public static void tryTriggerEvent(Company company, ConsoleUI ui) {
        if (random.nextInt(100) >= 8) return;

        // Znajdź pracownika, który może prosić o podwyżkę/premię
        Employee candidate = null;
        for (Employee e : company.getEmployees()) {
            if (!e.isOnLeave()) {
                candidate = e;
                break;
            }
        }

        if (candidate == null) return;

        // Losujemy scenariusz: true = premia, false = podwyżka
        boolean isBonus = random.nextBoolean();

        int baseAmount;
        String type;

        if (isBonus) {
            baseAmount = (random.nextInt(10) + 1) * 100;
            type = "premię";
        } else {
            baseAmount = (random.nextInt(5) + 1) * 100;
            type = "podwyżkę";
        }

        System.out.println("\n>>> EVENT: " + candidate.getName() + " prosi o " + type + " w wysokości " + baseAmount + " PLN!");

        // Menu wyboru
        System.out.println("\nCo robisz?");
        System.out.println("1. Zgadzam się");
        System.out.println("2. Nie zgadzam się");
        System.out.println("3. Podwajam stawkę");

        Scanner sc = new Scanner(System.in);
        int choice = sc.nextInt();

        switch (choice) {
            case 1 -> {
                // Zgoda
                candidate.setMotivation(Math.min(10, candidate.getMotivation() + 1));
                applyEffect(company, candidate, baseAmount, isBonus, 1);
                System.out.println(">>> Zgodziłeś się. Motywacja " + candidate.getName() + " wzrosła o 1.");
            }
            case 2 -> {
                // Odmowa
                candidate.setMotivation(Math.max(0, candidate.getMotivation() - 2));
                System.out.println(">>> Odmówiłeś. Motywacja " + candidate.getName() + " spadła o 2.");
            }
            case 3 -> {
                // Podwójna stawka
                candidate.setMotivation(Math.min(10, candidate.getMotivation() + 2));
                applyEffect(company, candidate, baseAmount, isBonus, 2);
                System.out.println(">>> Podwoiłeś stawkę! Motywacja " + candidate.getName() + " wzrosła o 2.");
            }
            default -> System.out.println("Nieprawidłowy wybór.");
        }
    }

    private static void applyEffect(Company company, Employee emp, int baseAmount, boolean isBonus, int multiplier) {
        int finalAmount = baseAmount * multiplier;

        if (isBonus) {
            // Premia - jednorazowe potrącenie z budżetu
            if (company.getCash() >= finalAmount) {
                company.deductCash(finalAmount);
                System.out.println(">>> Wypłacono premię: " + finalAmount + " PLN");
            } else {
                System.out.println(">>> Firma nie ma wystarczająco pieniędzy na premię!");
            }
        } else {
            // Podwyżka - dodajemy na stałe do pensji
            emp.increaseSalary(finalAmount);
            System.out.println(">>> " + emp.getName() + " otrzymał podwyżkę o " + finalAmount + " PLN!");
            System.out.println(">>> Nowa pensja: " + emp.getSalary() + " PLN");
        }
    }
}