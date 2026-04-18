//find the error and out_put(ambiguous error)
package com.corejava.method_overloading;

class Example18
{
	void m1(int i,float f)
	{
		System.out.println("int,float method");
	}
	 void m1(float f,int i)
	{
		System.out.println("float,int method");
	}
}
class MOV8a
{
	
	public static void main(String[] args) 
	{

		Example18 e1=new Example18();

		e1.m1(10,20.345f);
		e1.m1(20.345f,10);
		//e1.m1(10,20);
	}
			
}
