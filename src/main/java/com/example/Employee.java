package com.example;

public class Employee {
    private final String name;
    private final int salary;
    private int bonus;

    public Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public int getSalary() {
        return salary;
    }

    public int getBonus() {
        return bonus;
    }

    public void calculateBonus() {
        bonus = salary / 10;
    }
}
