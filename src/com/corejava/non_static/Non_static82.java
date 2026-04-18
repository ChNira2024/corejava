package com.corejava.non_static;

class AA
{
	void m1()
	{
		BB b = new BB();
		b.m2(this);
	}
	void print(String msg)
	{
		System.out.println(msg);
	}
}
class BB
{
	AA a;
	void m2(AA a)
	{
		this.a=a;
		
	}
	void m3(String msg)
	{
		a.print("msg");
	}		
}
class Non_static82
{

	public static void main(String[] args)throws ClassNotFoundException
	{
		AA a = new AA();
		a.m1();

		BB b = new BB();
		b.m3("Niranjana");
	}
}
	



		


