package com.corejava.method_overloading;
class Example9
{
	int x=m1();
	 int m1()
	{
		System.out.println("Example m1");	
		return 50;
	}
};
class Sample9 extends Example9
{
	int y=m1();
	int m1()
	{
		System.out.println("Sample m1");	
		return 60;
	}
};
class MOV24_With_Inheritance
{
	public static void main(String[] args)
	{
		Sample9 s1 = new Sample9();
		System.out.println("x:"+s1.x);
		System.out.println("x:"+s1.y);
		
	}
}
