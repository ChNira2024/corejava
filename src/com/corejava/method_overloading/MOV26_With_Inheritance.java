package com.corejava.method_overloading;
class Example12
{
	 int x=m1();
	 int m1()
	{
		System.out.println("Example m1");
		x=50;
		return 60;
	}
};
class Sample12 extends Example12
{
	 int x;
	 int m1()
	{
		System.out.println("Sample m1");	
		x=70;
		return 80;
	}
};
class MOV26_With_Inheritance
{
	public static void main(String[] args)
	{
		Sample12 s1 = new Sample12();
		Example12 e1 = s1;
		System.out.println("x:"+s1.x);
		System.out.println("x:"+e1.x);
		
	}
}
