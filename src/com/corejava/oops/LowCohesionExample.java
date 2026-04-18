package com.corejava.oops;
class EmployeeManager {
    private String name;
    private double salary;

    public EmployeeManager(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    // Method to get employee name
    public String getName() {
        return name;
    }

    // Method to calculate annual salary (Business Logic)
    public double calculateAnnualSalary() {
        return salary * 12;
    }

    // Method to generate report (Unrelated to Business Logic)
    public void generateReport() {
        System.out.println("Employee Report:");
        System.out.println("Name: " + name);
        System.out.println("Annual Salary: " + calculateAnnualSalary());
    }

    // Method to save employee details (Data Persistence, unrelated responsibility)
    public void saveToDatabase() {
        System.out.println("Saving employee " + name + " to the database...");
    }
}

public class LowCohesionExample {
    public static void main(String[] args) {
        EmployeeManager emp = new EmployeeManager("John Doe", 5000);

        System.out.println("Annual Salary: " + emp.calculateAnnualSalary());

        emp.generateReport();  // Generates a report
        emp.saveToDatabase();  // Saves employee to DB
    }
}
/*
Annual Salary: 60000.0
Employee Report:
Name: John Doe
Annual Salary: 60000.0
Saving employee John Doe to the database...

*/