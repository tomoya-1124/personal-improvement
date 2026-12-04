package java_practice.EmployeeManagement.src;

public class Employee {
    private final int employeeId;
    private String name;
    private int age;
    private double salary;

    public Employee(int employeeId, String name, int age, double salary) {
        this.employeeId = employeeId;
        this.name = name;
        this.age = age;
        this.salary = salary;
    }
    public int getEmployeeId() {
        return employeeId;
    }
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
    public double getSalary() {
        return salary;
    }
    public void setSalary(double salary) {
        if (salary >= 0) {
            this.salary = salary;
        }
        else {
            throw new IllegalArgumentException("月給は0以上である必要があります。");
        }
    }
    public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        }
        else {
            throw new IllegalArgumentException("年齢は0以上である必要があります。");
        }
    }
    public void setName(String name) {
        this.name = name;
    }
    public int calculateAnnualSalary(){
        return (int) (salary * 12);
    }
    
}

