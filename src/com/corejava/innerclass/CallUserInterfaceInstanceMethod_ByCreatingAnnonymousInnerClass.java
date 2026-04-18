package com.corejava.innerclass;
interface Calculator 
{
    int add(int a, int b);
}

public class CallUserInterfaceInstanceMethod_ByCreatingAnnonymousInnerClass 
{
    public static void main(String[] args) 
	{
        // Creating an anonymous inner class implementing Calculator
        Calculator calculator = new Calculator() 
		{
            @Override
            public int add(int a, int b) 
			{
                return a + b;
            }
        };

        // Print the generated class name
        System.out.println("Anonymous Inner Class Name: " + calculator.getClass().getName());

        // Call the method
        System.out.println("Sum: " + calculator.add(5, 10));
    }
}
/*
Anonymous Inner Class Name: AnonymousInnerClassImplementInterface$1
Sum: 15

*/