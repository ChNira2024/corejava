//find the error and out_put(referenced type overloaded methods)
package com.corejava.method_overloading;

class MOV11
{
	void m1(Object obj)		
	{
		System.out.println("Object arg");
	}
	void m1(Example e)
	{
		System.out.println("Sample arg");
	}
	
	 void m1(Sample s)
	{
		System.out.println("Sample arg");
	}
	/*void m1(Test t)
	{
		System.out.println("Test arg");
	}*/
	public static void main(String[] args) 
	{

		MOV11 obj = new MOV11();

		obj.m1(new Example());
		obj.m1(new Sample());
		obj.m1("abc");
		//obj.m1(new Test());

		obj.m1(null);
		obj.m1((Sample)null);
		//obj.m1((Test)null);

	}
			
}
