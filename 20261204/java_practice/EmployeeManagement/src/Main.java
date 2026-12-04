package java_practice.EmployeeManagement.src;
import java.util.ArrayList;
import java.util.List;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import java.util.InputMismatchException;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
        EmployeeService employeeService = new EmployeeService();
        int choice;
        while (true) {
            System.out.print("======== 社員管理システム ===================\n"
                + "1. 社員一覧\n"
                + "2. 社員登録\n"
                + "3. 社員ID検索\n"
                + "4. 社員情報変更\n"
                + "5. 社員削除\n"
                + "6. 年収条件検索\n"
                + "7. 平均年収の表示\n"
                + "0. 終了\n"
                + "========================================\n"
                + "選択肢を入力してください: "
            );
            choice = scanner.nextInt();
        // System.out.print("======== 社員管理システム ===================\n"
        //         + "1. 社員一覧\n"
        //         + "2. 社員登録\n"
        //         + "3. 社員ID検索\n"
        //         + "4. 社員情報変更\n"
        //         + "5. 社員削除\n"
        //         + "6. 年収条件検索\n"
        //         + "7. 平均年収の表示\n"
        //         + "0. 終了\n"
        //         + "========================================\n"
        //         + "選択肢を入力してください: "
        // );
            if (choice < 0 || choice > 7) {
                System.out.println("無効な選択肢です。");
                continue;
            }
            else if (choice == 0) {
                System.out.println("終了します。");
                break;
            }
            switch (choice) {
                case 1:
                    System.out.println("選択:1\n"
                        +"ID\t名前\t年齢\t給与\t年収\n"
                    );
                    for (Employee employee : employeeService.getEmployees()) {
                    System.out.println(employee.getEmployeeId() + "\t" + employee.getName() + "\t" + employee.getAge() + "\t" + employee.getSalary() + "\t" + employee.calculateAnnualSalary());
                }
                System.out.println("登録社員数: " + employeeService.getEmployees().size()+"人");
                break;
            case 2:
                System.out.println("選択:2\n"
                    +"登録する社員の名前を入力してください。\n");
                    String name = scanner.next();
                    System.out.println("登録する社員の年齢を入力してください。\n");
                    int age = scanner.nextInt();
                    System.out.println("登録する社員の給与を入力してください。\n");
                    double salary = scanner.nextDouble();
                    employeeService.addEmployeeFromInput(
                    employeeService.getEmployees().size() + 1,
                    name,
                    age,
                    salary
                );
                    // +"名前: "
                    // +scanner.next()
                    // +"\n"
                    // +"年齢: "
                    // +scanner.nextInt()
                    // +"\n"
                    // +"給与: "
                    // +scanner.nextDouble()
                    // +"\n"

                // );

                
                System.out.println("社員を登録しました。");
                break;
            case 3:
                try {
                    System.out.println("選択:3\n"
                    +"検索する社員のIDを入力してください。\n"
                    // +"ID: "
                    // +scanner.nextInt()
                );
                
                    if (employeeService.exploreEmployeeById(scanner.nextInt())) {
                        System.out.println("社員情報を表示しました。");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("無効なIDです。");
                }
                // catch (NullPointerException e) {
                //     System.out.println("社員が見つかりませんでした。");
                // }
                catch (Exception e) {
                    System.out.println("エラーが発生しました: " + e.getMessage());
                }
                break;
            case 4:
                System.out.println("選択:4\n"
                    +"変更する社員のIDを入力してください。\n"
                        // +"ID: "
                        // +scanner.nextInt()
                );
                // employeeService.updateEmployeeInfo(0, null, 0, 0);  
                int employeeId = scanner.nextInt();
                System.out.println("変更後の名前を入力してください: ");
                String newName = scanner.next();
                System.out.println("変更後の年齢を入力してください: ");
                int newAge = scanner.nextInt();
                System.out.println("変更後の給与を入力してください: ");
                double newSalary = scanner.nextDouble();
                employeeService.updateEmployeeInfo(employeeId, newName, newAge, newSalary);
                System.out.println("社員情報を変更しました。");
                break;
            case 5:
                System.out.println("選択:5\n"
                    +"削除する社員のIDを入力してください。\n"
                    // +"ID: "
                    // +scanner.nextInt()
                );
                employeeService.deleteEmployee(scanner.nextInt());
                System.out.println("社員を削除しました。"); 
                break;
            case 6:
                System.out.println("選択:6\n"
                    +"年収条件を入力してください。\n"
                    // +"年収: "
                    // +scanner.nextDouble()
                );
                employeeService.searchEmployeesBySalary(scanner.nextDouble(), scanner.nextDouble());
                System.out.println("年収条件に一致する社員を表示しました。");
                break;
            case 7:
                System.out.println("選択:7\n"
                    +"平均年収を表示します。\n"
                );
                employeeService.displayAverageSalary();
                System.out.println("平均年収を表示しました。");
                break;
            // case 0:
            //     System.out.println("選択:0\n"
            //         +"終了します。\n"
            //     );
            //     return;
            default:
                System.out.println("無効な選択肢です。");
        }
    }
    
        // int numEmployees = scanner.nextInt();

        // EmployeeService employeeService = new EmployeeService();



        // List<Employee> employees = new ArrayList<>();
        // // List<Manager> managers = new ArrayList<>();
        // employees.add(new Employee("John Doe", 30, 5000.0));
        // employees.add(new Manager("Jane Smith", 25, 6000.0, 1000));
        // for (Employee employee : employees) {
        //     System.out.println("Employee: " + employee.getName());
        //     System.out.println("Age: " + employee.getAge());
        //     System.out.println("Salary: " + employee.getSalary());
        //     System.out.println("Annual Salary: " + employee.calculateAnnualSalary());
        // }
        // for (Manager manager : managers) {
        //     System.out.println("Manager: " + manager.getName());
        //     System.out.println("Age: " + manager.getAge());
        //     System.out.println("Salary: " + manager.getSalary());
        //     System.out.println("Annual Salary: " + manager.calculateAnnualSalary());
        //     System.out.println("Management Allowance: " + manager.getManagementAllowance());
        // }
    }
}
