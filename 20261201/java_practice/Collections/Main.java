package java_practice.Collections;
import java.util.ArrayList;
import java.util.List;

public class Main {
     public static void main(String[] args) {
       
    List<Employee> employees = new ArrayList<>();

    employees.add(new Employee("田中", 30, 300000));
    employees.add(new Employee("佐藤", 25, 250000));
    employees.add(new Employee("小林", 40, 350000));
    
    for (Employee employee : employees) {
        int salaryYear = employee.CalculateSalaryOfYear(employee.salaryMonth);
        if (salaryYear > 3000000) {
            System.out.println(employee.name + "の年収は" + salaryYear + "円です。");
        }
    }
}
}



