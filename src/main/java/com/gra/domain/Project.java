package com.gra.domain;

import com.gra.domain.employee.Employee;
import java.util.ArrayList;
import java.util.List;

public class Project {

    private String name;
    private int requiredWork;
    private int progress;
    private int reward;
    private List<Employee> team;
    private boolean paused = false;

    public Project(String name, int requiredWork, int reward) {
        this.name = name;
        this.requiredWork = requiredWork;
        this.reward = reward;
        this.progress = 0;
        this.team = new ArrayList<>();
    }

    public void addEmployee(Employee employee) {
        team.add(employee);
    }
    public void removeEmployee(Employee employee) {
    if (team.remove(employee)) {
        employee.setAssignedProject(null);
        System.out.println(employee.getName() + " został usunięty z projektu.");
    } else {
        System.out.println("Pracownik nie jest w tym projekcie.");
    }
}

    public void workOneTurn() {
        if (paused || isCompleted()) {
            return;
        }

        for (Employee e : team) {
            progress += e.work();
        }

        if (progress > requiredWork) {
            progress = requiredWork;
        }

        if (isCompleted()) {
            onProjectCompleted();
        }
    }

    public boolean isCompleted() {
        return progress >= requiredWork;
    }

    public String getName() {
        return name;
    }

    public int getRequiredWork() {
        return requiredWork;
    }

    public int getProgress() {
        return progress;
    }

    public List<Employee> getTeam() {
        return team;
    }

    public void pause() {
        this.paused = true;
    }

    public void resume() {
        this.paused = false;
    }

    public boolean isPaused() {
        return paused;
    }

    public String UzyskajNazwę() {
        return getName();
    }

    public int UzyskajPostęp() {
        return getProgress();
    }

    public int UzyskajWymaganąPracę() {
        return getRequiredWork();
    }
    public int getReward() {
    return reward;
    }

    public boolean ZostałUkończony() {
        return isCompleted();
    }
    public void onProjectCompleted() {
        for (Employee e : team) {
            if (e.getMotivation() < 10) {
                e.setMotivation(e.getMotivation() + 1);
                System.out.println(">>> " + e.getName() + 
                    " dostał +1 motywacji za ukończenie projektu \"" + name + "\"!");
            }
        }
    }
}