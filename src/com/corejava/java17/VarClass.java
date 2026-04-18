package com.corejava.java17;


class WithoutVar{
	String name = "Niranjana";
	int age = 27;
	double salary = 50000.50;
	
	public void display(){
		System.out.println(name);
		System.out.println(age);
		System.out.println(salary);
	}
}

public class VarClass {

	public static void main(String[] args) {
		
		var name = "Sisu";
		var age = 32;
		var salary = 445000.50;
		age=33;
				
		System.out.println(name);
		System.out.println(age);
		System.out.println(salary);
		System.out.println("----------");
		
		WithoutVar withoutVar = new WithoutVar();
		withoutVar.display();
		
	}

}
