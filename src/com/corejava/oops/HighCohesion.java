/*
Cohesion refers to the degree to which the elements of a class or module work together to achieve a single, well-defined purpose.

Types of Cohesion
High Cohesion: All methods and variables in the class are closely related to the main responsibility of the class.
Low Cohesion: The class contains methods and variables that are unrelated to each other.
*/
package com.corejava.oops;

class Employee 
{
    private String name;
    private double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }
}
class PayrollService 
{
    public double calculateAnnualSalary(Employee employee) 
	{
        return employee.getSalary() * 12;
    }
}
class ReportService 
{
    public void generateEmployeeReport(Employee employee) 
	{
        System.out.println("Employee Report:");
        System.out.println("Name: " + employee.getName());
        System.out.println("Annual Salary: " + employee.getSalary() * 12);
    }
}
public class HighCohesion 
{
    public static void main(String[] args) 
	{
        Employee employee = new Employee("John Doe", 5000);

        PayrollService payrollService = new PayrollService();
        double annualSalary = payrollService.calculateAnnualSalary(employee);
        System.out.println("Annual Salary: " + annualSalary);

        ReportService reportService = new ReportService();
        reportService.generateEmployeeReport(employee);
    }
}



/*
Here all the 3 classes are depend each oher...

output::-
-----------
Annual Salary: 60000.0
Employee Report:
Name: John Doe
Annual Salary: 60000.0


*/
