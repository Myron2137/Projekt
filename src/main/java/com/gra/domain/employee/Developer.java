package com.gra.domain.employee;

public class Developer extends Employee {

    public Developer(String name, int level, int salary) {
        super(name, level, salary);
    }

    @Override
    public int work() {
        if (isOnLeave()) {
            return 0;
        }
        return (int) (getSkill() * getMotivationMultiplier());
    }
}