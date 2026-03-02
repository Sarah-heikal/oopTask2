package com.sara.employeemanegment;
public class Employee {
    static int EmployeeCount = 0;
    protected String name;
    protected int ID;
    protected int baseSalary;
    public Employee(){
        EmployeeCount ++;
        ID = 100000 + EmployeeCount;
        name = "Unknown";
        baseSalary = 0;
    }
    public Employee(String name, int baseSalary) {
        EmployeeCount ++;
        ID = 100000 + EmployeeCount;
        this.name = name;
        this.baseSalary = baseSalary;
    }
    int calcSalary(){
        return baseSalary;
    }
    public void displayInfo() {
        System.out.println ("Name : " + name + "\nID : " + ID + "\nbaseSalary : " + baseSalary );
    }
    
}
