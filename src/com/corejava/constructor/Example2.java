package com.corejava.constructor;

class Example2
{
	int x;
	int y;
void setm(int x)
	{
		this.x=x;

	}
void setn(int y)
	{
		this.y=y;
	}
void display()
	{
		System.out.println(x);				//(output: 10,20,30,40,15,16,18,19)
		System.out.println(y);
	}
}