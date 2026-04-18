package com.corejava.constructor;
class Constructor2 
{
	public static void main(String[] args) 
	{
		Example2 e1 = new Example2();
		Example2 e2 = new Example2();
		e1.setm(10);
		e1.setn(20);
		e2.setm(30);
		e2.setn(40);
		e1.display();
		e2.display();
		e1.setm(15);
		e1.setn(16);
		e2.setm(18);
		e2.setn(19);
		e1.display();
		e2.display();

	}
}

