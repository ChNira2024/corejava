package com.corejava.method_overloading;
class Example5
{
	void m1(float f)
	{
		System.out.println("Example float-arg");	
	}
};
class Sample5 extends Example5
{
	void m1(int a)
	{
		System.out.println("Sample int-arg");	
	}
	void m1(long l)
	{
		System.out.println("Sample long-arg");	
	}
	void m1(float f)
	{
		System.out.println("Sample float-arg");	
	}
};
class MOV19_With_Inheritance
{
	public static void main(String[] args)
	{
		Sample5 s1 = new Sample5();

		s1.m1(50);
		s1.m1('a');
		s1.m1(50L);

		Example5 e1 = new Sample5();
		e1.m1(50);
		e1.m1('a');
		//e1.m1(50L);
	}
}
