package com.corejava.constructor_overloading;

class Const_chaining5 extends Example3
{
	void m1()
	{
		
		System.out.println("B m1");
	}
	 void m2()
	{
		System.out.println("B m2");				// we can convert non-final method to final method
	}
	public static final void main(String[] args) 
	{
		Const_chaining2 c1 = new Const_chaining2();

		c1.m1();
		c1.m2();
		c1.m3();

	}
}


//class Const_chaining3 extends Const_chaining5		// error: if a main method is final, then we can not derive any sub class from that main method
//{
//	public static  void main(String[] args) 
//	{
//		Const_chaining3 c1 = new Const_chaining3();
//
//		c1.m1();
//		c1.m2();
//		c1.m3();
//	}
//}
