package com.corejava.multi_constructor;
class Multiple_Constructor2
{
	public static void main(String[] args) 
	{

		Name2 n1 = new Name2();
		Name2 n2 = new Name2(4);
		Name2 n3 = new Name2("M");
		Name2 n4 = new Name2(6.0);
		

	}
		
}
class Name2
{
	int x;
	{
		x=10;
		System.out.println("hhi");
	}
	void wish()
	{
		
		System.out.print("Hello!");
	}
	Name2()
	{
	  wish();
	  System.out.println("\tNiranjana");
	}
	Name2(int a)
	{
		wish();
		System.out.println("\tsusanta");
	}
	Name2(String s)
	{
		wish();
		System.out.println("\tsisu");
	}
	Name2(double d)
	{
		wish();
		System.out.println("\tsisu");
	}

}
