package com.sara.employeemanegment;
public class EmployeeManegment {
    public static void main(String[] args) {
        Employee employee1 = new Employee("Mariam", 10000);
        FullTimeEmployee employee2 = new FullTimeEmployee("Malak" , 9000, 500);
        PartTimeEmployee employee3 = new PartTimeEmployee("Asmaa", 50, 160);
        System.out.println("Employee 1 salary : " + employee1.calcSalary());
        System.out.println("Employee 2 salary : " + employee2.calcSalary());
        System.out.println("Employee 3 salary : " + employee3.calcSalary());
        employee1.displayInfo();
        employee2.displayInfo();
        employee3.displayInfo();
    }
}
