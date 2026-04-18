//find the error and out_put(referenced type overloaded methods)
package com.corejava.method_overloading;

interface Foo2{}
class Alpha{}
class Beta2 extends Alpha implements Foo2{}
class MOV13
{
	void m2(Foo2 f)		
	{
		System.out.println("Foo param");
	}
	void m3(Alpha a)
	{
		System.out.println("Alpha param");
	}
	
	
	public static void main(String[] args) 
	{

		MOV13 obj = new MOV13();

		obj.m2(new Beta2());

		obj.m3(null);
		

	}
			
}
