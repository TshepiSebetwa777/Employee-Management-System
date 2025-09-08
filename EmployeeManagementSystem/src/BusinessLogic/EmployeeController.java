
package BusinessLogic;

import java.util.ArrayList;
import java.util.List;
import model.ContractEmployee;
import model.Employee;
import model.FullTimeEmployee;
import model.PartTimeEmployee;

class EmployeeController {
    private List<Employee> employees;
    private int nextId;
    
    public EmployeeController() {
        employees = new ArrayList<>();
        nextId = 1;
    }
    
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }
    
    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employees);
    }
    
    public List<Employee> getEmployeesByDepartment(String department) {
        List<Employee> result = new ArrayList<>();
        for (Employee emp : employees) {
            if (emp.getDepartment().equalsIgnoreCase(department)) {
                result.add(emp);
            }
        }
        return result;
    }
    
    public int getNextId() {
        return nextId++;
    }
    
    public double calculateTotalMonthlyPayroll() {
        double total = 0;
        for (Employee emp : employees) {
            total += emp.calculateMonthlyPay();
        }
        return total;
    }
    
    public int getEmployeeCount() {
        return employees.size();
    }
    
    public Employee createFullTimeEmployee(String name, String department, double salary, double bonus) {
        Employee fEmployee = new FullTimeEmployee(getNextId(), name, department, salary, bonus);
        return fEmployee;
    }
    
    public Employee createPartTimeEmployee(String name, String department, double rate, int hours) {
        Employee Emp = new PartTimeEmployee(getNextId(), name, department, rate, hours); 
        return Emp;
    }
    
    public Employee createContractEmployee(String name, String department, double amount, int months) {
        Employee Emp = new ContractEmployee(getNextId(), name, department, amount, months);
        return Emp;
    }
}
