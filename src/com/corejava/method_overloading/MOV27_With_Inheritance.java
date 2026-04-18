package com.corejava.method_overloading;
class Example13
{
	static int x=m1();
	static int m1()
	{
		System.out.println("Example m1");
		x=50;
		return 60;
	}
};
class Sample13 extends Example13
{
	static int x;
	static int m1()
	{
		System.out.println("Sample m1");	
		x=70;
		return 80;
	}
};
class MOV27_With_Inheritance
{
	public static void main(String[] args)
	{
		Sample13 s1 = new Sample13();
		Example13 e1 = s1;
		System.out.println("x:"+s1.x);
		System.out.println("x:"+e1.x);
		
	}
}
