package model;

public class ContractEmployee extends Employee
{
    private double contractAmount;
    private int contractMonths;
    
    public ContractEmployee(int id, String name, String department, double contractAmount, int contractMonths)
    {
        super(id, name, department);
        this.contractAmount = contractAmount;
        this.contractMonths = contractMonths;
    }
    
    @Override
    public double calculateMonthlyPay()
    {
        double monthlyPay = contractAmount / contractMonths;
        return monthlyPay;
    }
    
    @Override
    public String toString() 
    {
        return super.toString() + 
               String.format(" | Type: Contract | Monthly Pay: R", calculateMonthlyPay());
    }
    
    public double getContractAmount() { 
        return contractAmount; 
    }
    public int getContractMonths() { 
        return contractMonths; 
    }
}



