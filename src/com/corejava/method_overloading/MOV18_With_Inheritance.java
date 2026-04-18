package com.corejava.method_overloading;
class Example4
{
	void m1(int a)
	{
		System.out.println("Example int-arg");
	}
	void m1(char ch)
	{
		System.out.println("Example char-arg");	
	}
};
class Sample4 extends Example4
{
	void m1(float f)
	{
		System.out.println("Sample float-arg");	
	}
	void m1(char ch)
	{
		System.out.println("Sample char-arg");	
	}
};
class MOV18_With_Inheritance
{
	public static void main(String[] args)
	{
		Sample4 s1 = new Sample4();

		s1.m1(50);
		s1.m1('a');
		s1.m1(50L);

		Example4 e1 = new Sample4();
		e1.m1(50);
		e1.m1('a');
		//e1.m1(50L);
	}
}
