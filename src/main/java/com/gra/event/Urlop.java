package com.gra.urlop;

import com.gra.domain.Company;
import com.gra.domain.employee.Employee;
import java.util.Random;

public class Urlop {

    private static final Random random = new Random();

    public static void tryTriggerEvent(Company company) {

        if (random.nextInt(100) >= 10) {
            return;
        }

        Employee candidate = null;
        for (Employee e : company.getEmployees()) {
            if (!e.isOnLeave()) {
                candidate = e;
                break;
            }
        }

        if (candidate == null) {
            return;
        }

        int leaveDuration = random.nextInt(3) + 1;
        candidate.takeLeave(leaveDuration);

        System.out.println("\n>>> EVENT: " + candidate.getName() + 
            " poprosił o urlop na " + leaveDuration + " tury! <<<");
    }
}