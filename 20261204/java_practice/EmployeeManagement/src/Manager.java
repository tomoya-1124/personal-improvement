package java_practice.EmployeeManagement.src;

public class Manager extends Employee {
    private int managementAllowace;

    public Manager(int employeeId, String name, int age, double salary, int managementAllowace) {
        super(employeeId, name, age, salary);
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
