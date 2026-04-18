package com.corejava.constructor_overloading;

class Const_chaining2 extends Example3
{
	void m1()
	{
		
		System.out.println("B m1");
	}
	 void m2()
	{
		System.out.println("B m2");				// we can convert non-final method to final method
	}
	public static final void main(String[] args) 
	{
		Const_chaining2 c1 = new Const_chaining2();

		c1.m1();
		c1.m2();
		c1.m3();

	}
}
