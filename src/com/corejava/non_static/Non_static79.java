package com.corejava.non_static;
class Example11
{
	
	static
	{
		System.out.println("Example SB---class is loaded");
		Example11 e = new Example11();
		Sample.m1(e);
	}
	Example11()
	{
		System.out.println("Example constructor---object is created");
	}
	void print(String msg)
	{
		System.out.println("msg");
	}
	
}
class Sample
{
	static Example11 e1;
	static void m1(Example11 e)
	{
		e1=e;
	}
	static void m2(String msg)
	{
		e1.print(msg);
	}
}
class Non_static79
{
     	
	static
		{
		System.out.println("Example SB----class is loaded");
		}

	public static void main(String[] args)throws ClassNotFoundException
	{
		Class.forName("Example");
		Sample.m2("Niranjana");
	}
}
	



		


