package java_practice.Salary;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Employee employee1 = new Employee();
        employee1.name = "田中";
        employee1.age = 30;
        employee1.salary_month = 300000;

        Employee employee2 = new Employee();
        employee2.name = "佐藤";
        employee2.age = 25;
        employee2.salary_month = 250000;

        Employee employee3 = new Employee();
        employee3.name = "小林";
        employee3.age = 40;
        employee3.salary_month = 350000;

        int salary_year = employee1.CalculateSalaryOfYear(employee1.salary_month);
        
        List<Employee> employees = new ArrayList<>();

        employees.add(employee1);
        employees.add(employee2);
        employees.add(employee3);
    }
}
