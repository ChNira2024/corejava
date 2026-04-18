//referenced type widening
package com.corejava.method_overloading;

class Example17
{
	void m1(Example17 e)
	{
		System.out.println("Example");
	}
}
class Sample17 extends Example17
{
	void m1(Sample17 s)
	{
		System.out.println("Sample");
	}
}
class MOV8
{
	
	public static void main(String[] args) 
	{

		Sample17 s1=new Sample17();

		s1.m1(new Example17());
		s1.m1(new Sample17());
		//s1.m1(new Test());
		//s1.m1("abc");
		s1.m1(null);
	}
			
}
