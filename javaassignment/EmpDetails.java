import java.util.Scanner;

class Employee {
    String name;
    int employeeID;
    double basicSalary;
    double da;
    double hra;
    double totalSalary;

    public Employee(String name, int employeeID, double basicSalary) {
        this.name = name;
        this.employeeID = employeeID;
        this.basicSalary = basicSalary;
        this.da = 0.5 * basicSalary;
        this.hra = 0.2 * basicSalary;
        this.totalSalary = basicSalary + da + hra;
    }

    public void display() {
        System.out.println("Employee ID: " + employeeID);
        System.out.println("Name: " + name);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("DA (50%): " + da);
        System.out.println("HRA (20%): " + hra);
        System.out.println("Total Salary: " + totalSalary);
        System.out.println("---------------------------");
    }
}

public class EmpDetails {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Employee[] employees = new Employee[10];
        
        for (int i = 0; i < 10; i++) {
            System.out.println("Enter details for Employee " + (i + 1) + ":");
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Employee ID: ");
            int employeeID = sc.nextInt();
            System.out.print("Basic Salary: ");
            double basicSalary = sc.nextDouble();
            sc.nextLine(); 
            
            employees[i] = new Employee(name, employeeID, basicSalary);
        }

        for (Employee emp : employees) {
            emp.display();
        }
        
        sc.close();
    }
}
