package model;

public class FullTimeEmployee extends Employee
{
    private double annualSalary;
    private double bonus;
    
    public FullTimeEmployee(int id, String name, String department, double annualSalary, double bonus)
    {
        super(id, name, department);
        this.annualSalary = annualSalary;
        this.bonus = bonus;
    }
    
    @Override
    public double calculateMonthlyPay()
    {
        double monthlyPay = (annualSalary / 12) + (bonus / 12);
        return monthlyPay;
    }
    
    public double getAnnualSalary() { 
        return annualSalary; 
    }
    public double getBonus() { 
        return bonus; 
    }

    @Override
    public String toString() {
        return "FullTimeEmployee{" + "annualSalary=" + annualSalary + ", bonus=" + bonus + '}';
    }
    
    
}

