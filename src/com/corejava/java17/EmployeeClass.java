package com.corejava.java17;

public class EmployeeClass {

	int id;
	String name;
	
	public void setId(int id) {
		this.id=id;
	}
	public int getId() {
		System.out.println(id);
		return id;
	}
	
	public void setName(String name) {
		
		this.name=name;
	}
	public String getName() {
		System.out.println(name);
		return name;
	}
	
	
	public static void main(String[] args) {
		 
		EmployeeClass e1 = new EmployeeClass();
		e1.setId(666);
		e1.setName("raja");
		
		e1.getId();
		e1.getName();
		
		
		EmployeeRecord erecord = new EmployeeRecord(56, "rani");
		System.out.println(erecord.id());
		System.out.println(erecord.name());
	}
	
}
