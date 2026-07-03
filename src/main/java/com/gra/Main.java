package com.gra;

import com.gra.domain.Company;
import com.gra.domain.Project;
import com.gra.domain.employee.Developer;
import com.gra.domain.employee.Tester;
import com.gra.engine.GameEngine;
import com.gra.ConsoleUI;

public class Main {
    public static void main(String[] args) {
        Company company = new Company("Januszex", 50000.0);

        company.hireEmployee(new Developer("Anna", 8, 7000));
        company.hireEmployee(new Tester("Piotr", 6, 6000));

        Project project = new Project("Mobile App", 40, 20000);
        company.startProject(project);

        ConsoleUI ui = new ConsoleUI();
        GameEngine engine = new GameEngine(company, ui);

        engine.start();
    }
}