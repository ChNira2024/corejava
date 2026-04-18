package com.corejava.method_overloading;
class Example1
{
	void m1(int a)
	{
		System.out.println("Example int-arg");
	}
};
class Sample1 extends Example1
{
	void m1(float f)
	{
		System.out.println("Sample float-arg");	
	}
};
class MOV15_With_Inheritance
{
	public static void main(String[] args)
	{
		Sample1 s1 = new Sample1();

		s1.m1(50);
		s1.m1('a');
		s1.m1(50L);

		Example1 e1 = new Sample1();
		e1.m1(50);
		e1.m1('a');
		//e1.m1(50L);
	}
}
