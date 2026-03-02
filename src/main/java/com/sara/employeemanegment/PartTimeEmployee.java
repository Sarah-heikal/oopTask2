package com.sara.employeemanegment;
public class PartTimeEmployee extends Employee{
    private int hourRate, hoursWorked;
    public PartTimeEmployee(String name, int hourRate, int hoursWorked){
        super(name, 0);
        this.hourRate = hourRate;
        this.hoursWorked = hoursWorked;
    }
    @Override
    int calcSalary() {
        return hourRate * hoursWorked; 
    }
    @Override
    public void displayInfo() {
        System.out.println ("Name : " + name + "\nID : " + ID + "\nHour rate : " + hourRate + "\nHours worked : " + hoursWorked);
    }
}
