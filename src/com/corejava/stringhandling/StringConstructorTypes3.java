package com.corejava.stringhandling;
class StringConstructorTypes3
{
	public static void main(String[] args) 
	{
		char[] ch = {'a','b','c','d','e','f'};
		String s7 =  new String(ch,2,3);
		System.out.println(s7);
	}
}
