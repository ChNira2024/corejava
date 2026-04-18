//find the error and out_put
package com.corejava.method_overloading;

class Example14
{
	static void m1(byte b)
	{
		System.out.println("byte-arg");
	}
}

class MOV5a
{
	
	public static void main(String[] args) 
	{
		//m1(50);
		Example14.m1((byte)50);

		byte b=50;
		Example14.m1(b);	
	}
			
}
