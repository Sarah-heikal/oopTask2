package com.sara.employeemanegment;
public class FullTimeEmployee extends Employee{
    private int bonus;
    public FullTimeEmployee(String name, int baseSalary , int bonus) {
        super(name, baseSalary);
        this.bonus = bonus;
    }
    @Override
    int calcSalary() {
        return super.calcSalary() + bonus; 
    }

    @Override
    public void displayInfo() {
        System.out.println ("Name : " + name + "\nID : " + ID + "\nbaseSalary : " + baseSalary + "\nBonus : " + bonus);
    }
}
