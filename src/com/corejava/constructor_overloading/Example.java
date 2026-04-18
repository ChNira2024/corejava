package com.corejava.constructor_overloading;

class Example
{
	Example()
	{
		System.out.println("Ex No-arg constructor");
	}
	
	Example(int a)
	{
		System.out.println("Ex int-arg constructor");
	}
	
	Example(String str)
	{
		System.out.println("Ex String-arg constructor");
	}
	void m1()
	{
		System.out.println("A m1");
	}
	
	final void m2()
	{
		System.out.println("A m2");
	}
	
	void m3()
	{
		System.out.println("A m1");
	}
}