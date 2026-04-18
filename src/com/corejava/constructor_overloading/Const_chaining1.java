package com.corejava.constructor_overloading;

class Const_chaining1 extends Example
{
	void m1()
	{
		
		System.out.println("B m1");
	}
	 /* void m2()								// final method can not override
	{
		System.out.println("B m2");				// final method can not override
	}*/
	public static void main(String[] args) 
	{
		Const_chaining1 c1 = new Const_chaining1();

		c1.m1();
		c1.m2();
		c1.m3();

	}
}
