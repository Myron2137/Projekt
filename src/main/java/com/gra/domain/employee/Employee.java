package com.gra.domain.employee;

import com.gra.domain.Project;

public abstract class Employee {

    private String name;
    private int level;
    private int salary;
    private Project assignedProject = null;
    private int onLeaveTurns = 0;
    private int motivation = 5;

    public Employee(String name, int level, int salary) {
        this.name = name;
        this.level = level;
        this.salary = salary;
    }

    public abstract int work();

    // ==================== GETTERY ====================
    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
    }

    public int getSalary() {
        return salary;
    }

    public int getSkill() {
        return level;
    }

    public Project getAssignedProject() {
        return assignedProject;
    }

    public int getMotivation() {
        return motivation;
    }

    public boolean isOnLeave() {
        return onLeaveTurns > 0;
    }

    // ==================== SETTERY ====================
    public void setAssignedProject(Project project) {
        this.assignedProject = project;
    }

    public void setMotivation(int motivation) {
        this.motivation = Math.max(0, Math.min(10, motivation));
    }
    
        public void increaseSalary(int amount) {
        this.salary += amount;
    }

    // ==================== LOGIKA URLOPU ====================
    public void takeLeave(int turns) {
        this.onLeaveTurns = turns;
    }

    public void reduceLeave() {
        if (onLeaveTurns > 0) {
            onLeaveTurns--;

            if (onLeaveTurns == 0) {
                motivation = Math.min(10, motivation + 1);
                System.out.println(">>> " + name + " wrócił z urlopu i czuje się zmotywowany (+1 motywacja)!");
            }
        }
    }

    // ==================== MOTYWACJA ====================
    protected double getMotivationMultiplier() {
        if (motivation == 0) return 0.0;
        if (motivation <= 3) return 0.5;
        if (motivation <= 6) return 1.0;
        if (motivation <= 9) return 1.5;
        return 2.0;
    }
}