package java_practice.Polymorphism;

public class Manager extends Employee {
    private int managementAllowace;

    public Manager(String name, int age, double salary, int managementAllowace) {
        super(name, age, salary);
        if (managementAllowace < 0) {
            throw new IllegalArgumentException("管理職手当は0以上である必要があります。");
        }
        this.managementAllowace = managementAllowace;
    }

    public int getManagementAllowance() {
        return managementAllowace;
    }

    public void setManagementAllowance(int managementAllowace) {
        this.managementAllowace = managementAllowace;
    }
    @Override 
    public int calculateAnnualSalary() {
        return (int) ((getSalary() + managementAllowace) * 12);
    }
    
}
