package com.corejava.method_overloading;
class Example11
{
	int x=m1();
	static int m1()
	{
		System.out.println("Example m1");	
		return 50;
	}
};
class Sample11 extends Example11
{
	int y=m1();
	static int m1()
	{
		System.out.println("Sample m1");	
		return 60;
	}
};
class MOV25_With_Inheritance
{
	public static void main(String[] args)
	{
		Sample11 s1 = new Sample11();
		System.out.println("x:"+s1.x);
		System.out.println("x:"+s1.y);
		
	}
}
