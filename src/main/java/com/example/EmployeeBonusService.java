package com.example;

import java.util.List;

public class EmployeeBonusService {

    public void calculateBonuses(List<Employee> employees) {
        employees.stream()
                .filter(e -> e.getSalary() > 1000)
                .forEach(e -> e.calculateBonus());
    }
}
