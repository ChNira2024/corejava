//find the error and out_put(referenced type overloaded methods)
package com.corejava.method_overloading;

interface Foo{}
class Beta  implements Foo{}
class MOV12
{
	void m1(Object obj)		
	{
		System.out.println("Object param");
	}
	void m1(Foo f)
	{
		System.out.println("Foo param");
	}
	
	
	public static void main(String[] args) 
	{

		MOV12 obj = new MOV12();

		obj.m1(new Beta());

		obj.m1(null);
		

	}
			
}
