package com.corejava.method_overloading;
class Example7
{
	void m1(String s)
	{
		System.out.println("Example String-arg");	
	}
};
class Sample7 extends Example7
{
	void m1(Object obj)
	{
		System.out.println("Sample Object-arg");	
	}
};
class MOV21_With_Inheritance
{
	public static void main(String[] args)
	{
		Sample7 s1 = new Sample7();
		s1.m1("a");
		s1.m1(10);

		Example7 e1 = new Sample7();
		e1.m1("a");
		//e1.m1(10);
	}
}
