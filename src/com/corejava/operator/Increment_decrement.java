package com.corejava.operator;
class Increment_decrement 
{
	public static void main(String[] args) 
	{
	/*	int a = 10;
		a++;
		System.out.println(a); */			//(output: 11 )
		
	/*	int a = 10;
		a--;
		System.out.println(a); */			//(output: 9 )

	/*	int a = 10;
		System.out.println(a++);			//(output: 10 )
		System.out.println(a);
		System.out.println(++a);
		System.out.println();  */				//(output: 11 )

		int x = 10;
		System.out.println(++x);
		System.out.println("x:"+x); 			//(output: 11 )

	/*	int x = 10;
		++x;
		System.out.println("x:"+x);	*/			//(output: 11 )

	/*	int y = 10;
		y--;
		System.out.println("y:"+y);	*/		//(output: 9 )

	/*	int x = 1;
		System.out.println(x++);
		System.out.println(x); 			//(output: 1 and 2 )

		x = 1;
		System.out.println(++x);
		System.out.println(x); */			//(output: 2 and 2 )

	/*	int x = 10;
		int y = ++x;
		System.out.println("x:"+x);
		System.out.println("y:"+y);
		x = 10;
		y = x++;
		System.out.println("x:"+x);
		System.out.println("y:"+y); */		//(output: 11 11 11 10 )

	/*	int x = 10;
		int y = x++ + ++x + x++ + x++ + --x + x-- - ++x;
		System.out.println(x);
		System.out.println(y); */			//(output: 13 and 60 )

	/*	int x = 1;
		int y = x++ + ++x;
		System.out.println(x);
		System.out.println(y); */				//(output: 3 and 4 )

	/*	int x = 1;
		int y = ++x + --x - x-- - x++ - ++x;
		System.out.println(x);
		System.out.println(y); */				//(output: 2 and 0 )

	/*	int x = 1;
		int y = x++ + ++x + x++ + ++x;
		System.out.println(x);
		System.out.println(y);	*/				//(output: 5 and 12 )

	/*	int x = 1;
		++x;
		int y = x++ + ++x - x-- + --x;
		System.out.println(x);
		System.out.println(y); */				//(output: 2 and 4 )

	/*	int[] a = {5,10,15};
		int i = 0,num;
		num = a[++i] + ++i +(++i);
		System.out.println(i);
		System.out.println(num); */				//(output: 3 and 15 )

	/*	int x = 1;
		x = ++x;
		System.out.println(x);
		x = 1;
		x = x++;
		System.out.println(x);	*/				//(output: 2 and 1 )

	/*	int i = 1;
		if(i++ == 1)
		{
			System.out.println("hi");
		}
		i = 1;
		if(++i == 1)
		{
			System.out.println("hello");
		}
		System.out.println(i);	*/			//(output: hi and 2 )

	/*	int i= 1;
		while(i++<=4)
		{
			System.out.println(i+"->hello");
		}
		System.out.println("after loop i:"+i);
		System.out.println();
		i = 1;
		while(++i<=4)
		{
				System.out.println(i+"->hello");
		}
		System.out.println("after loop i:"+i); */		//(output: 2->hello 3->hello 4->hello 5->hello after loop i:6 2->hello 3->hello 4->hello after loop i:5 )

//RULE : 1

	/*	10++;
		++10; */			//(can't use ++ and -- inliterals )
		
//RULE : 2

	/*	int i=10;
		i++;
		++i;
		System.out.println(i); */			//(output: 12 )

	/*	long l = 10;
		l++;
		++l;
		System.out.println(l); */			//(output: 12 )

	/*	float f = 10.0f;
		f++;
		++f;
		System.out.println(f); */			//(output: 12.0 )

	/*	double d = 10.0;
		d++;
		++d;
		System.out.println(d); */			//(Output: 12.o )

	/*	char ch = 'a';
		ch++;
		System.out.println(ch); */			//(output: b )

	/*	byte b = 1;
		b++;
		++b;
		System.out.println(b); 			//(output: 3 )

		byte b = 127;
		b++;
		System.out.println(b); 	*/		//(output : -128 )		//(128-256 = -128)


//RULE : 3

	/*	boolean bo = true;
		bo++;
		System.out.println(bo); */				//(error)

	/*	String s1 = "a";
		s1++;
		System.out.println(s1);	*/			//(error)	//(inc_decre can't supported String and Boolean )

	/*	final int i1 = 10;
		i1++;
		System.out.println(i1); */			//(error dought)

//RULE : 4

	/*	Increment_decrement id1 = new Increment_decrement();
		System.out.println(id1); */		//(output: Increment_decrement@52e922 )

	/*	int[] ia = new int[5];
		System.out.println(ia);	*/		//(output: [I@52e922 )


//RULE : 5

	/*	final int i1 = 10;
		final int i2 = i1+1;
		System.out.println(i1);
		System.out.println(i2); */			//(output: 10 11 )

	/*	final int i1 = 10;
		final int i2 = i1;
		final int i3 = i1+1;
		System.out.println(i1);
		System.out.println(i2);
		System.out.println(i3); */			//(utput: 10 10 11 )




		


	}
}
