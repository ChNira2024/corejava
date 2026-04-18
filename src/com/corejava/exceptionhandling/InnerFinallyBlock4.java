package com.corejava.exceptionhandling;
class InnerFinallyBlock4
{	
	public static void main(String[]args)
	{
															//163page															
		m1();												//exception raised in inner try,either inner   catch or outer catch not matched
	}
		
		static void m1()
		{
			try
			{
	
					System.out.println("in outer try");
					try
					{
						System.out.println("in inner try");	
						System.out.println(10/0);				
						
					}
					catch(NullPointerException e)
					{
						System.out.println("in inner catch");
					}
					finally
					{
						System.out.println("in inner finally");
					}
					System.out.println("after inner try/catch/finally");
			}
			catch(NullPointerException e)
			{
				System.out.println("in outer catch");
			}
			finally
			{
				System.out.println("in outer finally");	
			}
			
			System.out.println("Afterouter try/catch/finally");
		}
}
			
		