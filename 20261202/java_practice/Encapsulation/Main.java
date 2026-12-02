package java_practice.Encapsulation;

import java.util.ArrayList;
import java.util.List;
public class Main {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("John Doe", 10, 5000.0));
        employees.add(new Employee("Jane Smith", 25, 6000.0));

        for (Employee employee : employees) {
            if (employee.getSalary() < 0) {
                System.out.println("月給は0以上である必要があります。");
                continue;
            }
            if (employee.getAge() < 18 || employee.getAge() > 65) {
                System.out.println("年齢は18歳以上65歳以下である必要があります。");
                continue;
            }
            if (employee.calculateAnnualSalary() > 55000) {
                System.out.println("Annual Salary: " + employee.calculateAnnualSalary());
            }
        }
    }
}