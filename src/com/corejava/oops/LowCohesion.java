/*
Low Cohesion in Java ::-
------------------------
Cohesion refers to how closely related and focused the responsibilities of a class or module are.
Low Cohesion (❌ Bad Design) → A class does too many unrelated tasks, making it difficult to maintain.
High Cohesion (✅ Good Design) → A class does one specific job and has related responsibilities.

class EmployeeManager {
    public void addEmployee() {
        System.out.println("Adding Employee...");
    }

    public void calculateSalary() {
        System.out.println("Calculating Salary...");
    }

    public void generateReport() {
        System.out.println("Generating Employee Report...");
    }
}

Why is This Low Cohesion?
🚨 Too many responsibilities in one class!

addEmployee() → Related to employee management.
calculateSalary() → Related to payroll, not employee management.
generateReport() → Related to reporting, not employee management.
🔴 Issues:

If payroll changes, we modify EmployeeManager, which might affect employee operations.
Difficult to reuse: If another module needs salary calculation, we must use the entire EmployeeManager.

Refactoring to High Cohesion (✅ Good Design)::-
-------------------------------------------------
// Employee management
class EmployeeService 
{
    public void addEmployee() 
	{
        System.out.println("Adding Employee...");
    }
}

// Salary Calculation
class PayrollService 
{
    public void calculateSalary() 
	{
        System.out.println("Calculating Salary...");
    }
}

// Report Generation
class ReportService 
{
    public void generateReport() 
	{
        System.out.println("Generating Employee Report...");
    }
}

public class HighCohesionExample 
{
    public static void main(String[] args) 
	{
        EmployeeService employeeService = new EmployeeService();
        PayrollService payrollService = new PayrollService();
        ReportService reportService = new ReportService();

        employeeService.addEmployee();     // Output: Adding Employee...
        payrollService.calculateSalary();  // Output: Calculating Salary...
        reportService.generateReport();    // Output: Generating Employee Report...
    }
}


*/
package com.corejava.oops;

class Engine3 {
    void start() {
        System.out.println("Engine started");
    }

    void stop() {
        System.out.println("Engine stopped");
    }
}

class Car3 {
    private Engine3 engine = new Engine3();
    private String color;

    void startCar() {
        engine.start();
        System.out.println("Car started");
    }

    void stopCar() {
        engine.stop();
        System.out.println("Car stopped");
    }

    void paintCar(String color) {
        this.color = color;
        System.out.println("Car painted " + color);
    }

    void calculateFuelEfficiency(int milesDriven, int fuelUsed) {
        double efficiency = (double) milesDriven / fuelUsed;
        System.out.println("Fuel efficiency: " + efficiency + " miles per gallon");
    }
}

public class LowCohesion {
    public static void main(String[] args) {
        // Create a Car object
        Car3 myCar = new Car3();

        // Start the car
        myCar.startCar();

        // Stop the car
        myCar.stopCar();

        // Paint the car
        myCar.paintCar("Blue");

        // Calculate fuel efficiency
        myCar.calculateFuelEfficiency(400, 20);
    }
}
/*
Explanation:The Car class is doing too many unrelated tasks: it manages the engine, paints the car, and calculates fuel efficiency, making it have low cohesion.
outut::
Engine started
Car started
Engine stopped
Car stopped
Car painted Blue
Fuel efficiency: 20.0 miles per gallon
*/