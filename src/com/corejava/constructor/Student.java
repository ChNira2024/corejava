package com.corejava.constructor;

class Student
{
	Student(){}
	
	 Student(int Sno,String Sname,String Course,double Fee)
	{
		this.Sno=Sno;
		this.Sname=Sname;
		this.Course=Course;
		this.Fee=Fee;
	}
	int Sno;
	String Sname;
	String Course;
	double Fee;
void setA(int sno)
	{
		this.Sno=sno;
	}
int getA()
	{
		return Sno;
	}

void setB(String sname)
	{
		this.Sname=sname;
	}
String getB()
	{
		return Sname;
	}

void setC(String course)
	{
		this.Course=course;
	}
String getC()
	{
		return Course;
	}

void setD(double fee)
	{
		this.Fee=fee;
	}
double getD()
	{
		return Fee;
	}

void display()
	{
		System.out.println(Sno);
		System.out.println(Sname);
		System.out.println(Course);
		System.out.println(Fee);
	}

			

}
