package com.corejava.method_overloading;
class Example8
{
	void m1(String s)
	{
		System.out.println("Example String-arg");	
	}
	void m1(Integer io)
	{
		System.out.println("Example Object-arg");
	}
};
class Sample8 extends Example8
{
	void m1(Object obj)
	{
		System.out.println("Sample Object-arg");	
	}
	void m1(String s)
	{
		System.out.println("Sample String-arg");	
	}
	void m1(Integer io)
	{
		System.out.println("Sample Integer-arg");	
	}
};
class MOV22_With_Inheritance
{
	public static void main(String[] args)
	{
		Sample8 s1 = new Sample8();
		s1.m1("a");
		s1.m1(10);

		Example8 e1 = new Sample8();
		e1.m1("a");
		e1.m1(10);
	}
}
