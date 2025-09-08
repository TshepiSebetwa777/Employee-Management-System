package model;

public class PartTimeEmployee extends Employee
{
    private double hourlyRate;
    private int hoursPerWeek;
    
    public PartTimeEmployee(int id, String name, String department, double hourlyRate, int hoursPerWeek)
    {
        super(id, name, department);
        this.hourlyRate = hourlyRate;
        this.hoursPerWeek = hoursPerWeek;
    }
    
    @Override
    public double calculateMonthlyPay()
    {
        double monthlyPay = hourlyRate * hoursPerWeek * 4;
        return monthlyPay;
    }
    
    public double getHourlyRate() { 
        return hourlyRate; 
    }
    public int getHoursPerWeek() { 
        return hoursPerWeek; 
    }

    @Override
    public String toString() {
        return "PartTimeEmployee{" + "hourlyRate=" + hourlyRate + ", hoursPerWeek=" + hoursPerWeek + '}';
    }
    
    
}
