package com.corejava.multi_constructor;
class Multiple_Constructor3
{
	public static void main(String[] args) 
	{

		System.out.println("number of object created:"+Name4.count);

		System.out.println();
		Name4 n1 = new Name4();
		Name4 n2 = new Name4(4);
		Name4 n3 = new Name4("M");
		Name4 n4 = new Name4(6.0);

		System.out.println();
		System.out.println("number of object created:"+Name4.count);
		

	}
		
}
class Name4
{
	static int count=0;
	Name4()
	{
	 count++;
	  System.out.println("object created by using NPC");
	}
	Name4(int a)
	{
		count++;
		System.out.println("object created by using IPC");
	}
	Name4(String s)
	{
		  count++;
		System.out.println("object created by using SPC");
	}
	Name4(double d)
	{
	    count++;
		System.out.println("object created by using DPC");
	}

}
