package com.corejava.exceptionhandling;
class   Inner_Try_Catch6
{
	public static void main(String[] args) 
	{
		
		try
		{	
			System.out.println("in outer try");	
			try																//both inner catch and outer catch not matched
			{
				System.out.println("in inner try");
				System.out.println(10/0);
			}
			catch (NumberFormatException e)
			{
				System.out.println("in inner catch");
			}
			System.out.println("After inner try/catch");
		}
		catch(NumberFormatException e)
		{
			System.out.println("in outer catch");
		}
		System.out.println("after outer try/catch");
	}
}
