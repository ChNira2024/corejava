package com.corejava.multi_constructor;
class Multiple_Constructor4
{
	public static void main(String[] args) 
	{

		System.out.println();
		Name6 n1 = new Name6();
		Name6 n2 = new Name6(4);
		Name6 n3 = new Name6("M");
		Name6 n4 = new Name6(6.0);
		n1.wish();

	}
		
}
class Name6
{
	boolean executed = false;
	void wish()
	{
		if(executed)
		{
			throw new IllegalStateException("already Wished");
		}
		System.out.println("hello");
		executed = true;
	}

	Name6()
	{
	  System.out.print("object created by using NPC");
	  wish();
	}
	Name6(int a)
	{
		System.out.print("object created by using IPC");
		wish();
	}
	Name6(String s)
	{
		System.out.print("object created by using SPC");
		wish();
	}
	Name6(double d)
	{
		System.out.print("object created by using DPC");
		wish();
	}

}
