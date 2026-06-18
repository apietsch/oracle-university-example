package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

public class EmployeeBonusServiceTest {

    @Test
    public void calculatesBonusesForEmployeesWithSalaryOverOneThousand() {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Ana", 900));
        employees.add(new Employee("Bo", 1000));
        employees.add(new Employee("Cy", 1200));
        employees.add(new Employee("Dee", 2500));

        new EmployeeBonusService().calculateBonuses(employees);

        assertEquals(0, employees.get(0).getBonus());
        assertEquals(0, employees.get(1).getBonus());
        assertEquals(120, employees.get(2).getBonus());
        assertEquals(250, employees.get(3).getBonus());
    }
}
