package com.corejava.method_overloading;
class Example10
{
	void m1(Object obj)
	{
		System.out.println("Example Object-arg");	
	}
};
class Sample10 extends Example10
{
	void m1(Object obj)
	{
		System.out.println("Sample Object-arg");	
	}
	void m1(String s)
	{
		System.out.println("Sample String-arg");	
	}
};
class MOV23_With_Inheritance
{
	public static void main(String[] args)
	{
		Sample10 s1 = new Sample10();
		s1.m1("a");
		s1.m1(10);

		Example10 e1 = new Sample10();
		e1.m1("a");
		e1.m1(10);
	}
}
