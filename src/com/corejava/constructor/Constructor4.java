package com.corejava.constructor;
class  Constructor4
{
	public static void main(String[] args) 
	{
		Student s1 = new Student();
		s1.setA(101);
		s1.setB("sisu");
		s1.setC("core java");
		s1.setD(2000);

		System.out.println("Sno\t"+s1.getA());
		System.out.println("Sname\t"+s1.getB());
		System.out.println("Course\t"+s1.getC());
		System.out.println("Fee\t"+s1.getD());
		System.out.println();
		s1.display();

	}
}
