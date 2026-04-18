package com.corejava.innerclass;
class Outer4 
{
    private static String staticMessage = "Hello from Static Outer!";
    private String instanceMessage = "Hello from Instance Outer!";

    // Static Inner Class
    static class StaticInner 
	{
        void displayStaticMessage() 
		{
            // Can directly access static members of the outer class
            System.out.println("Accessing: " + staticMessage);
        }

        void displayInstanceMessage(Outer4 outer) 
		{
            // Can access non-static members only through an instance of the outer class
            System.out.println("Accessing: " + outer.instanceMessage);
        }
    }
}

public class AccessStaticAndInstanceMember_UsingStaticInnerClass 
{
    public static void main(String[] args) 
	{
        // Create an instance of the static inner class without an instance of the outer class
        Outer4.StaticInner inner = new Outer4.StaticInner();

        // Call methods in the static inner class
        inner.displayStaticMessage();

        // Create an instance of the outer class to access instance members
        Outer4 outer = new Outer4();
        inner.displayInstanceMessage(outer);
    }
}
/*
Accessing: Hello from Static Outer!
Accessing: Hello from Instance Outer!
*/