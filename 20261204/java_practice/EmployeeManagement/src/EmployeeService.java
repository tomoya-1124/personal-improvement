package java_practice.EmployeeManagement.src;
import java.util.ArrayList;
import java.util.List;

public class EmployeeService {
    private List<Employee> employees;

    public EmployeeService() {
        this.employees = new ArrayList<>();
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }
    public List<Employee> getEmployees() {
        return employees;
    }
    public void displayEmployeeDetails(Employee employee) {
        System.out.println("Employee ID: " + employee.getEmployeeId());
        System.out.println("Name: " + employee.getName());
        System.out.println("Age: " + employee.getAge());
        System.out.println("Salary: " + employee.getSalary());
        System.out.println("Annual Salary: " + employee.calculateAnnualSalary());
    }
    public void displayAllEmployees() {
        for (Employee employee : employees) {
            displayEmployeeDetails(employee);
            System.out.println("--------------------");
        }
    }
    // public void displayAllManagers() {
    //     for (Employee employee : employees) {
    //         if (employee instanceof Manager) {
    //             displayEmployeeDetails(employee);
    //             System.out.println("Management Allowance: " + ((Manager) employee).getManagementAllowance());
    //             System.out.println("--------------------");
    //         }
    //     }
    // }
    // public void displayAllEmployeesAndManagers() {
    //     for (Employee employee : employees) {
    //         displayEmployeeDetails(employee);
    //         if (employee instanceof Manager) {
    //             System.out.println("Management Allowance: " + ((Manager) employee).getManagementAllowance());
    //         }
    //         System.out.println("--------------------");
    //     }
    // }
    public void addEmployeeFromInput(int employeeId, String name, int age, double salary) {
        Employee employee = new Employee(employeeId, name, age, salary);
        addEmployee(employee);
    }
    public boolean exploreEmployeeById(int employeeId) {
        for (Employee employee : employees) {
            if (employee.getEmployeeId() == employeeId) {
                displayEmployeeDetails(employee);
                return true;
            }
        }
        System.out.println("社員ID " + employeeId + " は登録されていません。");
        return false;
    }
    public void updateEmployeeInfo(int employeeId, String newName, int newAge, double newSalary) {
        for (Employee employee : employees) {
            if (employee.getEmployeeId() == employeeId) {
                employee.setName(newName);
                employee.setAge(newAge);
                employee.setSalary(newSalary);
                System.out.println("Employee information updated successfully.");
                return;
            }
        }
        System.out.println("Employee with ID " + employeeId + " not found.");
    }
    public void deleteEmployee(int employeeId) {
        for (int i = 0; i < employees.size(); i++) {
            if (employees.get(i).getEmployeeId() == employeeId) {
                employees.remove(i);
                System.out.println("Employee with ID " + employeeId + " deleted successfully.");
                return;
            }
        }
        System.out.println("Employee with ID " + employeeId + " not found.");
    }
    public void searchEmployeesBySalary(double minSalary, double maxSalary) {
        for (Employee employee : employees) {
            if (employee.getSalary() >= minSalary && employee.getSalary() <= maxSalary) {
                displayEmployeeDetails(employee);
                System.out.println("--------------------");
            }
        }
    }
    public void displayAverageSalary() {
        if (employees.isEmpty()) {
            System.out.println("No employees available to calculate average salary.");
            return;
        }
        double totalSalary = 0;
        for (Employee employee : employees) {
            totalSalary += employee.getSalary();
        }
        double averageSalary = totalSalary / employees.size();
        System.out.println("Average Salary: " + averageSalary);
    }
}
    

    // public void displayEmployeeDetails(Employee employee) {
    //     System.out.println("Name: " + employee.getName());
    //     System.out.println("Age: " + employee.getAge());
    //     System.out.println("Salary: " + employee.getSalary());
    //     System.out.println("Annual Salary: " + employee.calculateAnnualSalary());
    // }


