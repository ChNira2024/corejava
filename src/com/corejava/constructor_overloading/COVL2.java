package com.corejava.constructor_overloading;

class COVL2 extends Example
{
	COVL2()
	{
		System.out.println("sa no-arg constructor");
	}
	COVL2(String str)
	{
		super(10);
		System.out.println("sa string-arg constructor");
	}

	public static void main(String[] args) 
	{
		COVL2 c1 =  new COVL2();
	
		COVL2 c2 =  new COVL2("abc");

	}
}
