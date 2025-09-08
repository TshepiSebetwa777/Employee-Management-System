package model;

import java.util.ArrayList;
import java.util.List;

public class EmployeeModel 
{
    private List<Employee> employees;
    private int nextId;
    
    public EmployeeModel() 
    {
        employees = new ArrayList<>();
        nextId = 1;
    }
    
    public void addEmployee(Employee employee)
    {
        employees.add(employee);
    }
    
    public List<Employee> getAllEmployees()
    {
        return new ArrayList<>(employees);
    }
    
    public List<Employee> getEmployeesByDepartment(String department)
    {
        List<Employee> result = new ArrayList<>();
        for (Employee emp : employees) 
        {
            if (emp.getDepartment().equalsIgnoreCase(department))
            {
                result.add(emp);
            }
        }
        return result;
    }
    
    public int getNextId() 
    {
        return nextId++;
    }
    
    public double calculateTotalMonthlyPayroll() 
    {
        double total = 0;
        for (Employee emp : employees) {
            total += emp.calculateMonthlyPay();
        }
        return total;
    }
    
    public int getEmployeeCount()
    {
        return employees.size();
    }    
}


