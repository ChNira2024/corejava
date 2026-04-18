package com.corejava.operator;
class Typepromotion 
{
	public static void main(String[] args) 
	{
	 /*    int i1 =10;
		float f1 =20;
		float f2= i1+f1;
		System.out.println(f2);  */		//(output: 30.0)

		/* int i1 =10;
		float f1 =20;
		int i3= i1+f1;
		System.out.println(i3);		//( error: incompatible types: possible lossy conversion from float to int)

		int i1 =10;
		boolean bo =true;
		int i2 =i1+bo;
		System.out.println(i2); */		//(error: bad operand types for binary operator '+')

	/*	byte b1 =50;
		byte b2 =100;
		byte b3 =b1+b2;
		System.out.println(b3);  */		//(error: incompatible types: possible lossy conversion from int to byte)

	/*	byte b1 =50;
		byte b2 =100;
		byte b3 =(byte)b1+b2;
		System.out.println(b3);	*/		//(error: incompatible types: possible lossy conversion from int to byte)

	/*	byte b1 =50;
		byte b2 =100;
		byte b3 =(byte)(b1+b2);
		System.out.println(b3);	*/		//(output: -106)

	/*	short s1 =10;
		short s2 =20;
		short s3 =s1+s2;
		System.out.println(s3);*/		//(error: incompatible types: possible lossy conversion from int to short)

	/*	char ch1 ='a';
		char ch2 ='b';
		char ch3 ='a'+'b';
		System.out.println(ch3);  */	//(output: ? )

	/*	byte b3 =10+20;
		System.out.println(b3); */	//(output: 30 )

	/*	byte b3 =126+1;
		System.out.println(b3); */	//(output: 127 )

	/*	byte b3 =126+2;
		System.out.println(b3); */	//(byte out of range )

	/*	byte b3 =10L+20;
		System.out.println(b3); */	//(//(error: incompatible types: possible lossy conversion from int to short))
	
	/*	byte b3 =(byte)10L+20;
		System.out.println(b3);  */		//(output: 30 )

	/*	byte b3 =(int)10L+20;
		System.out.println(b3);  */	//(output: 30 )

	/*	byte b3 =(int)(10L+20);
		System.out.println(b3); */	//(output: 30 )

	/*	char ch1 = 'a'+'b';
		System.out.println(ch1); */		//(output: ?)

	/*	char ch1 ='a'+'b';
		char ch2 =ch1+'c';
		System.out.println(ch2); */	//(error)

		/* write a program to add two integer and result print*/

	/*	int a=10;
		int b=20;
		int c=a+b;
		System.out.println(c);
		System.out.println("the addition of"+a+"and"+b+"is"+c);
		System.out.println("the addition of"+"10"+"and"+b+"is"+30);
		System.out.println("the addition of 10"+"and"+20+"is"+30);
		System.out.println("the addition of 10 and"+20+"is"+30);
		System.out.println("the addition of 10 and"+"20"+"is"+30);
		System.out.println("the addition of 10 and 20"+"is"+30);
		System.out.println("the addition of 10 and 20"+ "is"+30);
		System.out.println("the addition of 10 and 20 is"+30);
		System.out.println("the addition of 10 and 20 is"+"30");
		System.out.println("the addition of 10 and 20 is 30");   */

		/*byte b1 =10;
		System.out.println(b1);

		byte b2 =b1+20;
		System.out.println(b1);	//(error)

		char ch1 =b1+10;
		System.out.println(b1);	//(error)

		double d1 = 40.0;
		System.out.println(d1); */	//(output: 40.0 )

		//int i1 = 20;
		//System.out.println(i1);		//(output: 20)

		//byte b1 = i1+30;
		//System.out.println(b1);		//(error)

		//byte b2 = (int)i1+30;
		//System.out.println(b2);		//(error)

		//byte b3 = (byte)i1+40;
		//System.out.println(b3);		//(error)

	/*	float f1 = (byte)20;
		System.out.println(f1);		//(output: 20.0 )
		double d1 = f1;
		System.out.println(d1);	*/	//(output: 20.0 )

	/*final byte b1 = 10;
		final byte b2 = 20;
			  byte b3 = 10+20;
		System.out.println(b3); */	//(output: 30 )

	/*	final byte b1 = 10;
		final byte b2 = 20;
		 byte b3 = b1+b2;
		System.out.println(b3);  */		//(output: 30 )

	/*	final char ch1 = 'a';
		final char ch2 = 'b';
		 char ch3 = ch1+ch2;
		System.out.println(ch3); */	//(output: ? )

	/*	final char ch1 = 'a';
		final char ch2 = 'b';
		 int i3 = ch1+ch2;
		System.out.println(i3); */	//(output: 195)
		
	/*	final short s1 = 40;
		final short s2 = 20;
		 byte b3 = s1+s2;
		System.out.println(b3); */		//(output: 60)

	/*	final long L1 = 10;
		final long L2 = 20;
		 byte b3 = (byte)(L1+L2);
		System.out.println(b3);	*/		//(output: 30 )

	/*	final long L1 = 10;
		final long L2 = 20;
		float f1 = (byte)(L1+L2);
		System.out.println(f1);	*/		//(output: 30.0 )

	/*	final long L1 = 10;
		final long L2 = 20;
		 byte b3 = (byte)(L1+L2);
		System.out.println(b3); */		//(output: 30 )

	/*	final byte b1; 
		final byte b2;
			b1 = 10;
			b2 = 20;
		byte b3 = b1+b2;
		System.out.println(b3);	*/	//(error)

	/*	final char ch1; 
		final char ch2;
			ch1 = 10;
			ch2= 20;
		char ch3 = ch1+ch2;
		System.out.println(ch3); */	//(error)

	/*	final byte b1; 
		final byte b2;
			b1 = 10;
			b2 = 20;
		int i3 = b1+b2;
		System.out.println(i3);	*/	//(output: 30 )

	/*	final byte b1; 
		final byte b2;
			b1 = 10;
			b2 = 20;
		char ch1 = b1+b2;
		System.out.println(ch1); */	//(error)

		




	}
}
