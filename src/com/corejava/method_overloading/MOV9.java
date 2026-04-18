//find the error and out_put(referenced type overloaded methods)
package com.corejava.method_overloading;

class MOV9
{
	void m1(Example e)
	{
		System.out.println("Example arg");
	}
	 void m1(Sample s)
	{
		System.out.println("Sample arg");
	}
	public static void main(String[] args) 
	{

		MOV9 obj = new MOV9();

		obj.m1(new Example());
		obj.m1(new Sample());
		//obj.m1("abc");
		obj.m1(null);

		Example e1 = new Example();
		Example e2 = new Sample();
		Sample s1 = new Sample();
		Example e3 = null;
		Sample s2 = null;

		obj.m1(e1);	obj.m1(e2);	obj.m1(s1);	obj.m1(e3);	obj.m1(s2);


	}
			
}
