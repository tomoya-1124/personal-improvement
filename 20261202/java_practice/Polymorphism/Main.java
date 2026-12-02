package java_practice.Polymorphism;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        // List<Manager> managers = new ArrayList<>();
        employees.add(new Employee("John Doe", 30, 5000.0));
        employees.add(new Manager("Jane Smith", 25, 6000.0, 1000));
        for (Employee employee : employees) {
            System.out.println("Employee: " + employee.getName());
            System.out.println("Age: " + employee.getAge());
            System.out.println("Salary: " + employee.getSalary());
            System.out.println("Annual Salary: " + employee.calculateAnnualSalary());
        }
        // for (Manager manager : managers) {
        //     System.out.println("Manager: " + manager.getName());
        //     System.out.println("Age: " + manager.getAge());
        //     System.out.println("Salary: " + manager.getSalary());
        //     System.out.println("Annual Salary: " + manager.calculateAnnualSalary());
        //     System.out.println("Management Allowance: " + manager.getManagementAllowance());
        // }
    }
}
