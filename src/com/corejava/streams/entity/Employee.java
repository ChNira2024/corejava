package com.corejava.streams.entity;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

class Employee {
    private int id;
    private String name;
    private String dept;
    private double salary;
    private LocalDate joindate;

    // Constructor
    public Employee(int id, String name, String dept, double salary, LocalDate date) {
        this.id = id;
        this.name = name;
        this.dept = dept;
        this.salary = salary;
        this.joindate = date;
    }

    // Getters
    public String getDept() { return dept; }
    public String getName() { return name; }
    public double getSalary() { return salary; }
    public int getId() { return id; }
    public LocalDate getJoindate() {return joindate;}

    @Override
    public String toString() {
        return id + "-" + name + " - " + dept + " - " + salary + "-" + joindate;
    }
    
    public static void main(String[] args) {
		System.out.println("This is Employee Class");
		
		List<Employee> employees = List.of(
                new Employee(1, "Niranjana", "IT", 50000, LocalDate.of(2023, 5, 10)),
                new Employee(2, "Susanta", "HR", 40000, LocalDate.of(2021, 3, 15)),
                new Employee(3, "Nira", "IT", 60000, LocalDate.of(2024, 1, 20)),
                new Employee(4, "Sisu", "Finance", 45000, LocalDate.of(2022, 7, 5))
        );
		
		//There is a List of Employees. Get all employees from "IT" department
		List<Employee> allEmp_From_IT_Department = employees.stream()
																									.filter(res->res.getDept().equals("IT"))
																									.toList();
		System.out.println("All Employees from 'IT' Department :+"+allEmp_From_IT_Department);
		
		//There is a List of Employees. Get only employees name from "IT" department
		List<String> getName_From_IT_Department = employees.stream()
																									.filter(res->res.getDept().equals("IT"))
																									.map(res->res.getName())
																									.toList();
		System.out.println("Get Employees Name from 'IT' Department :+"+getName_From_IT_Department);
		
		//There is a List of Employees. Get Salary of an employees based on "IT" department
		List<Double> getSal_From_IT_Department = employees.stream()
																								.filter(res->res.getDept().equals("IT"))
																								.map(Employee::getSalary)
																								.toList();
		System.out.println("Get Employees Salary based on 'IT' Department :+"+getSal_From_IT_Department);
		
		//There is a List of Employees. Get both Salary and department of an employees based on "IT" department
		List<String>  getSalAndDept_From_IT_Department = employees.stream()
																											.filter(res->res.getDept().equals("IT"))
																											.map(res->res.getDept()+"-"+res.getSalary())
																											.toList();
		System.out.println("Get Employees Salary and Dept based on 'IT' Department :+"+getSalAndDept_From_IT_Department);
		
		List<Map.Entry<String, Double>> result = employees.stream()
																					        .filter(e -> "IT".equals(e.getDept()))
																					        .map(e -> Map.entry(e.getDept(), e.getSalary()))
																					        .toList();
		System.out.println("Get Employees Salary and Dept based on 'IT' Department :+"+result);
		
	  //There is a List of Employees. Get Salary of an employees based on "HR" department
		List<Double> getSal_From_HR_Department = employees.stream()
																									.filter(res->"HR".equals(res.getDept()))
																									.map(Employee::getSalary)
																									.toList();
		System.out.println("Get Employees Salary based on 'HR' Department :+"+getSal_From_HR_Department);
		
		//There is a List of Employees. Get name and dept for all employees.
		List<String> getName_And_Dept = employees.stream()
																					.map(e->e.getName()+"-"+e.getDept())
																					.toList(); //single field	        Employee::getName
		System.out.println("Get Employees name and dept :+"+getName_And_Dept);   //combine fields	e -> e.getName() + e.getDept()
		
		//There is a List of Employees. Find employees with salary > 50k
		 List<Employee>  salGreaterThan50k = employees.stream()
				 																		.filter(e->e.getSalary()>50000)
				 																		.toList();
		 System.out.println("Get Employees whose salary > 50000 :+"+salGreaterThan50k);
		
		 //There is a List of Employees. Count number of employees in "IT" Department
		 Long numberOfIT_Employee = employees.stream().filter(e->e.getDept().equals("IT")).count();
		 Long numberOfIT_Employee2 = employees.stream().map(e->e.getDept()).count();
		 System.out.println("Count Number of IT Employee :"+numberOfIT_Employee);//2
		 System.out.println("Count Number of IT Employee2 :"+numberOfIT_Employee2);//4
		 
		 //There is a List of Employees. Count each employess in each Department
		 Map<String, Long> countAllEmployee_inEachDept = employees.stream()
				 																								.collect(Collectors.groupingBy(Employee::getDept,Collectors.counting()));
		 System.out.println("Count All Employee In Each Department :"+countAllEmployee_inEachDept);
				

		 //Find salary and department based on department” .But no specific dept given
		 //means: Group employees by department and get salary info for each department
		 Map<String, List<Double>> getBoth_Dept_Salary_inEachDept = employees.stream()
				 																												.collect(Collectors.groupingBy(Employee::getDept,Collectors.mapping(Employee::getSalary, Collectors.toList())));//important
		 System.out.println("Count All Employee In Each Department :"+getBoth_Dept_Salary_inEachDept);
		 
		 // You have a list of employees. Group employees based on their department.“Categorize employees by department”
		Map<String,List<Employee>> group_Emp_basedOn_Dept = employees.stream().collect(Collectors.groupingBy(Employee::getDept));
		System.out.println("Group employees based on their department :"+group_Emp_basedOn_Dept);
		 
		//“Given a list of employees, group them by department and count how many employees are in each department.”
		Map<String,Long> group_Emp_Count_inEachDept = employees.stream()
																											.collect(Collectors.groupingBy(Employee::getDept,Collectors.counting()));
		System.out.println("Group employees based on their department and count:"+group_Emp_Count_inEachDept);
		
		//“Given a list of employees, find the average salary for each department.”
		Map<String,Double> avgSal_inEachDept = employees.stream()
																								.collect(Collectors.groupingBy((Employee::getDept),Collectors.averagingDouble(Employee::getSalary)));
		System.out.println("Find Average Salary for each Department:"+avgSal_inEachDept);
		
		//“Given a list of employees, find the highest salary in each department.”
		Map<String, Optional<Employee>> highestSal = employees.stream()
																										.collect(Collectors.groupingBy(Employee::getDept,Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))));
		System.out.println("Find Highest Salary in each Department:"+highestSal);
		
		//“Given a list of employees, find the lowest salary in each department.”
		Map<String, Optional<Employee>> lowestSal = employees.stream()
																									   .collect(Collectors.groupingBy(Employee::getDept,Collectors.minBy(Comparator.comparingDouble(Employee::getSalary))));
		System.out.println("Find Lowest Salary in each Department:"+lowestSal);
		 
	    //“Given a list of employees,, “Sort employees based on salary (ascending )”
		List<Employee> sortedEmployeeAscending = employees.stream()
																									.sorted(Comparator.comparing(Employee::getSalary))
																									.toList();
		System.out.println("Sorted Employee based on salary(Ascending) :"+sortedEmployeeAscending);
		
		//“Given a list of employees,, “Sort employees based on salary (descending )”
		List<Employee> sortedEmployeeDescending = employees.stream()
																									.sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
																									.toList();
		System.out.println("Sorted Employee based on salary(Descending) :"+sortedEmployeeDescending);
		
		// “Given a list of employees, find the top 3 highest paid salary only.”
		List<Double> top3HighestSalary = employees.stream()
																				 .map(e->e.getSalary())
																				 .sorted(Comparator.reverseOrder())
																				 .limit(3)
																				 .toList();
		System.out.println("Top 3 highest salary only: "+top3HighestSalary);
		
		//“Given a list of employees, Top 3 salaries with employee details (name, dept, salary)”
		List<Employee> top3HighestSalary_Emp =  employees.stream()
																								.sorted(Comparator.comparing(Employee::getSalary).reversed())
																								.limit(3)
																								.toList();
		System.out.println("Top 3 highest salary  and employee dedetails: "+top3HighestSalary_Emp);
		
		// “Given a list of employees, find the second highest salary only”
		Double secondHighestSalaryOnly = employees.stream()
																			        .map(Employee::getSalary)
																			        .distinct()
																			        .sorted(Comparator.reverseOrder())
																			        .skip(1).findFirst().orElse(null);
		System.out.println("Second Highest salary  only: "+secondHighestSalaryOnly);
		
		// “Given a list of employees, find the second highest salary with employee details”
				Optional<Employee> secondHighestSalary_Emp = employees.stream().
						                                                                                           sorted(Comparator.comparing(Employee::getSalary).reversed()).
						                                                                                           findFirst();
				System.out.println("Second Highest salary  with employee details: "+secondHighestSalary_Emp.get());   //important
				
		// “Given a list of employees, remove duplicate employees from the list.”
				List<Employee> uniqueEmp = employees.stream()
				        .distinct()
				        .toList();
				System.out.println("Unique employee : "+uniqueEmp);
				
		//“Partition employees into two groups based on salary: salary > 50k
				Map<Boolean, List<Employee>> salGreaterThan = employees.stream()
				        																			.collect(Collectors.partitioningBy(e -> e.getSalary() > 50000));
				System.out.println(salGreaterThan);
				
       // “Convert a list of employees into a map where key is employee id and value is employee object.”
				Map<Integer, Employee> convertList_toMap = employees.stream()
				        .collect(Collectors.toMap(
				                Employee::getId,
				                e -> e
				        ));
				System.out.println("Convert List to Map :"+convertList_toMap);
				
	//“Get employees who joined after 2022.”
				List<Employee> joindate = employees.stream()
				        .filter(e -> e.getJoindate().isAfter(LocalDate.of(2022, 12, 31)))
				        .toList();				
				System.out.println("Get who join after 2022  :"+joindate);	
	}
}