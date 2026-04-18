package com.corejava.java8;
import java.util.function.Supplier;

public class Practice
{
	public static void main(String[] args)
	{
	 Supplier<Employee> str	= ()->new Employee();
		System.out.println("Strings are in lambda :"+str.get());

	 Supplier<Employee> strr	= Employee::new;
		System.out.println("Strings are in CR :"+strr.get());

		 
	}
}