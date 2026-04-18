package com.corejava.java8;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;



public class ConstructorReferenceRealTimeExample 
{
    public static void main(String[] args) 
	{
        // List of employee names
        List<String> employeeNames = Arrays.asList("Alice", "Bob", "Charlie", "Diana");

        // Using Constructor Reference to map names to Employee objects
        List<Employee> employees = mapToEmployee(employeeNames, Employee::new); //Employee::new replaces the need for a lambda like (name) -> new Employee(name).

        // Print Employee names
        employees.forEach(employee -> System.out.println("Employee Name: " + employee.getName()));
    }

    // Helper Method: Maps a list of names to Employee objects
    public static List<Employee> mapToEmployee(List<String> names, Function<String, Employee> constructorRef) 
	{
        List<Employee> employeeList = new ArrayList<>();
        for (String name : names) {
            employeeList.add(constructorRef.apply(name)); // Create Employee object
        }
        return employeeList;
    }
}


/*
o/p:
Employee Name: Alice
Employee Name: Bob
Employee Name: Charlie
Employee Name: Diana


List<Employee> employees = employeeNames.stream()
                                        .map(Employee::new)
                                        .collect(Collectors.toList());

*/