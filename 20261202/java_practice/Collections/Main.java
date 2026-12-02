package java_practice.Collections;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("John Doe", 30, 5000.0));
        employees.add(new Employee("Jane Smith", 25, 6000.0));

        for (Employee employee : employees) {
            if (employee.calculateAnnualSalary() > 55000) {
                System.out.println("Annual Salary: " + employee.calculateAnnualSalary());
            }
        }
    }
}
