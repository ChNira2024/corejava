package com.corejava.method_overloading;
class Example6
{
	void m1(Object obj)
	{
		System.out.println("Example Object-arg");	
	}
};
class Sample6 extends Example6
{
	void m1(String s)
	{
		System.out.println("Sample String-arg");	
	}
};
class MOV20_With_Inheritance
{
	public static void main(String[] args)
	{
		Sample6 s1 = new Sample6();
		s1.m1("a");
		s1.m1(10);

		Example6 e1 = new Sample6();
		e1.m1("a");
		e1.m1(10);
	}
}
