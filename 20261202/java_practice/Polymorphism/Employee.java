package java_practice.Polymorphism;

public class Employee {
    String name;
    int age;
    double salary;

    public Employee(String name, int age, double salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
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

