package com.corejava.method_overloading;
class Example2
{
	void m1(float f)
	{
		System.out.println("Example2 float-arg");
	}
};
class Sample2 extends Example2
{
	void m1(int a)
	{
		System.out.println("Sample2 int-arg");	
	}
};
class MOV16_With_Inheritance
{
	public static void main(String[] args)
	{
		Sample2 s1 = new Sample2();

		s1.m1(50);
		s1.m1('a');
		s1.m1(50L);

		Example2 e1 = new Sample2();
		e1.m1(50);
		e1.m1('a');
		//e1.m1(50L);
	}
}
