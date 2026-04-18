package com.corejava.stringhandling;
class StringConstructorTypes5
{
	public static void main(String[] args) 
	{
		byte[] b = {97,98,99};
		String s9 =  new String(b,1,1);
		System.out.println(s9);
	}
}
