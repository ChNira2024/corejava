package com.corejava.superkw;
class Test3   //NSB always excutes before constructor..//NSB excutes some logic in every object creation..//
{
	Test3()
	{
		System.out.println("Hi ..I'm Non-arg Constructor");
	}
	 
	{
		System.out.println("Hi ..I'm NSB");
	}
		
}

class Sample2
{

	public static void main(String[]args)
	{
		Test t1 = new Test();
		
	}
}


