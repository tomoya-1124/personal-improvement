package java_practice.Inheritance;

public class Main {
    public static void main(String[] args) {
        Manager manager = new Manager("John Doe", 30, 5000.0, 1000);
        System.out.println("Manager: " + manager.getName());
        System.out.println("Age: " + manager.getAge());
        System.out.println("Salary: " + manager.getSalary());
        System.out.println("Annual Salary: " + manager.calculateAnnualSalary());
        System.out.println("Management Allowance: " + manager.getManagementAllowance());
    }
}
