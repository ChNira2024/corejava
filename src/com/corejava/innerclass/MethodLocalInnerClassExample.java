package com.corejava.innerclass;
class Outer 
{
    private String message = "Hello from Outer Class!";
	int x=10;
	static int y=20;

    void display() 
	{
        System.out.println("Outer Class Display Method");

        // Local Inner Class
        class LocalInner 
		{
            void printMessage() 
			{
                System.out.println("Message from Local Inner Class: " + message);
            }
			public void sum(int i,int j)
			{
				System.out.println("The sum:"+(i+j));
			}
			public void methodTwo()
			{
				System.out.println(x);//10
				System.out.println(y);//20
			}
        }

        // Create an instance of the local inner class
        LocalInner localInner = new LocalInner();
        localInner.printMessage();
		
		LocalInner i=new LocalInner();
		i.sum(10,20);
		i.methodTwo();
    }
}

public class MethodLocalInnerClassExample 
{
    public static void main(String[] args) 
	{
        Outer outer = new Outer(); //new Outer().display();
        outer.display(); // Access the method that uses the local inner class
    }
}
/*
Outer Class Display Method
Message from Local Inner Class: Hello from Outer Class!
*/