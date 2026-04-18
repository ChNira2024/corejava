package com.corejava.multi_constructor;
class Multiple_Constructor3a
{
	public static void main(String[] args) 
	{

		System.out.println("number of object created:"+Name5.count);

		System.out.println();
		Name5 n1 = new Name5();
		Name5 n2 = new Name5(4);
		Name5 n3 = new Name5("M");
		Name5 n4 = new Name5(6.0);

		System.out.println();
		System.out.println("number of object created:"+Name5.count);
		

	}
		
}
class Name5
{
	static int count=0;
	{
		count++;
	}
	Name5()
	{
	  System.out.println("object created by using NPC");
	}
	Name5(int a)
	{
		System.out.println("object created by using IPC");
	}
	Name5(String s)
	{
		System.out.println("object created by using SPC");
	}
	Name5(double d)
	{
		System.out.println("object created by using DPC");
	}

}
