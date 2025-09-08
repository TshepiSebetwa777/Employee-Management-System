package BusinessLogic;

import java.util.List;
import java.util.Scanner;
import model.Employee;
import BusinessLogic.EmployeeController;


public class EmployeeManagementSystem {
    private static EmployeeController controller;
    private static Scanner scanner;
    
    public static void main(String[] args) {
        controller = new EmployeeController();
        scanner = new Scanner(System.in);
        
        boolean running = true;
        
        while (running) {
            displayMenu();
            int choice = getMenuChoice();
            
            switch(choice) {
                case 1:
                    addEmployee();
                    break;
                case 2:
                    viewAllEmployees();
                    break;
                case 3:
                    viewEmployeesByDepartment();
                    break;
                case 4:
                    running = false;
                    System.out.println("Thank you for using the Employee Management System!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        
        scanner.close();
    }
    
    private static void displayMenu() {
        System.out.println("\n=== Employee Management System ===");
        System.out.println("1. Add Employee");
        System.out.println("2. View All Employees");
        System.out.println("3. View Employees by Department");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
    }
    
    private static int getMenuChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    private static void addEmployee() {
        System.out.println("\n--- Add New Employee ---");
        System.out.print("Enter employee name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter department: ");
        String department = scanner.nextLine();
        
        System.out.println("Select employee type:");
        System.out.println("1. Full-Time");
        System.out.println("2. Part-Time");
        System.out.println("3. Contract");
        System.out.print("Enter choice: ");
        
        int type = getMenuChoice();
        
        if (type < 1 || type > 3) {
            System.out.println("Invalid employee type.");
            return;
        }
        
        Employee employee = null;
        
        switch(type) {
            case 1: // Full-Time
                System.out.print("Enter annual salary: ");
                double salary = getDoubleInput();
                System.out.print("Enter annual bonus: ");
                double bonus = getDoubleInput();
                
                if (salary < 0 || bonus < 0) {
                    System.out.println("Invalid salary or bonus amount.");
                    return;
                }
                
                employee = controller.createFullTimeEmployee(name, department, salary, bonus);
                break;
                
            case 2: // Part-Time
                System.out.print("Enter hourly rate: ");
                double rate = getDoubleInput();
                System.out.print("Enter hours per week: ");
                int hours = getIntInput();
                
                if (rate < 0 || hours < 0) {
                    System.out.println("Invalid rate or hours.");
                    return;
                }
                
                employee = controller.createPartTimeEmployee(name, department, rate, hours);
                break;
                
            case 3: // Contract
                System.out.print("Enter contract amount: ");
                double amount = getDoubleInput();
                System.out.print("Enter contract duration (months): ");
                int months = getIntInput();
                
                if (amount < 0 || months < 1) {
                    System.out.println("Invalid contract amount or duration.");
                    return;
                }
                
                employee = controller.createContractEmployee(name, department, amount, months);
                break;
        }
        
        if (employee != null) {
            controller.addEmployee(employee);
            System.out.println("Employee added successfully!");
        }
    }
    
    private static void viewAllEmployees() {
        System.out.println("\n--- All Employees Report ---");
        List<Employee> employees = controller.getAllEmployees();
        
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }
        
        for (Employee emp : employees) {
            System.out.println(emp);
        }
        
        displaySummary();
    }
    
    private static void viewEmployeesByDepartment() {
        System.out.print("\nEnter department to filter: ");
        String department = scanner.nextLine();
        
        System.out.println("\n--- Employees in " + department + " Department ---");
        List<Employee> employees = controller.getEmployeesByDepartment(department);
        
        if (employees.isEmpty()) {
            System.out.println("No employees found in " + department + " department.");
            return;
        }
        
        for (Employee emp : employees) {
            System.out.println(emp);
        }
    }
    
    private static void displaySummary() {
        System.out.println("\n--- Summary ---");
        System.out.println("Total employees: " + controller.getEmployeeCount());
        System.out.printf("Total monthly payroll: R\n", controller.calculateTotalMonthlyPayroll());
    }
    
    private static double getDoubleInput() {
        try {
            return Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    private static int getIntInput() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}

