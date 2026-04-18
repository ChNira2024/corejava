package com.corejava.exceptionhandling;

class Example
{	
	void m1()
	{
		System.out.println("1");
		try
		{
				System.out.println("2");
				System.out.println(10/0);
				System.out.println("3");
		}
		catch (ArithmeticException ae)
		{
			System.out.println("4");
			try
			{
			System.out.println(10/0);
		
			}
			catch(ArithmeticException be)
			{
				System.out.println("5");
			}
			System.out.println("6");
		}			
		System.out.println("7");
	}
}

//System.out.println("1");
//try{
//	System.out.println("2");
//	int x=10/0;
//	System.out.println("3");
//	}
//catch(ArrayIndexOutOfBoundsException ae)
//{
//System.out.println("4");
//}
//System.out.println("5");
//
//System.out.println("1");
//try{
//	System.out.println("2");
//	int x=10/0;
//	System.out.println("3");
//	}
//catch(ArithmeticException ae)
//{
//System.out.println("4");
//}
//System.out.println("5");