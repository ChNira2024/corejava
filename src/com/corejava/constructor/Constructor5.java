package com.corejava.constructor;
class  Constructor5
{
	public static void main(String[] args) 
	{
		Student s1 = new Student(101,"sisu","core java",2000.0);

		System.out.println("Sno\t"+s1.getA());
		System.out.println("Sname\t"+s1.getB());
		System.out.println("Course\t"+s1.getC());
		System.out.println("Fee\t"+s1.getD()); 

	}
}
