package com.corejava.multi_constructor;
class Multiple_Constructor5
{
	public static void main(String[] args) 
	{

		System.out.println();
		Name7 n1 = new Name7();
		Name7 n2 = new Name7(4);
		Name7 n3 = new Name7("M");
		Name7 n4 = new Name7(6.0);
		n1.wish();

	}
		
}
class Name7
{
	boolean bo = false;
	void wish()
	{
		if(bo=false)
	
				System.out.println("hi");
	
		else
	
		       System.out.println("hello");
	   
	}

	Name7()
	{
	  System.out.print("object created by using Niranjana\t");
	  wish();
	}
	Name7(int a)
	{
		System.out.print("object created by using susanta\t");
		wish();
	}
	Name7(String s)
	{
		System.out.print("object created by using sisu\t");
		wish();
	}
	Name7(double d)
	{
		System.out.print("object created by using sisu\t");
		wish();
	}

}
