package com.corejava.method_overloading;
class Example3
{
	void m1(int a)
	{
		System.out.println("Example int-arg");
	}
};
class Sample3 extends Example3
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
class MOV17_With_Inheritance
{
	public static void main(String[] args)
	{
		Sample3 s1 = new Sample3();

		s1.m1(50);
		s1.m1('a');
		s1.m1(50L);

		Example3 e1 = new Sample3();
		e1.m1(50);
		e1.m1('a');
		//e1.m1(50L);
	}
}
