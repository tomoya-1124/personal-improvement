package java_practice.Collections; 
 public class Employee {

    String name;
    int age;
    int salaryMonth;

        public Employee(String name, int age, int salaryMonth) {
            this.name = name;
            this.age = age;
            this.salaryMonth = salaryMonth;
        }
          int CalculateSalaryOfYear(int salary_month){
        return salary_month * 12;

    }
    }