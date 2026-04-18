package com.corejava.multi_constructor;
class Multiple_Constructor1
{
	public static void main(String[] args) 
	{

		Name3 n1 = new Name3();
		Name3 n2 = new Name3(4);
		Name3 n3 = new Name3("M");
		Name3 n4 = new Name3(6.0);
		

	}
		
}
class Name3
{
	void wish()
	{
		
		System.out.print("Hello!");
	}
	Name3()
	{
	  wish();
	  System.out.println("\tNiranjana");
	  
	}
	Name3(int a)
	{
		wish();
		System.out.println("\tsusanta");
	}
	Name3(String s)
	{
		wish();
		System.out.println("\tsisu");
	}
	Name3(double d)
	{
		System.out.println("\tsisu");
		wish();
	}

}
