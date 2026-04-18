package com.corejava.java8;

//Employee Class
class Employee {
	private String name;
	public int age;

	// Constructor
	Employee(String name, int age) {
		this.name = name;
		this.age = age;
	}

	Employee(String name) {
		this.name = name;
	}

	Employee() {
		this.name = "raja";
		this.age = 1;
	}

	public String getName() {
		return name;
	}
}