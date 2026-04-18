// Parent class
package com.corejava.innerclass;

class Parent 
{
    void display() 
	{
        System.out.println("Parent class display method");
    }
}

public class CallUserClassInstanceMethodAndCreateNewMethod_ByCreatingAnnonymousInnerClass
{
    public static void main(String[] args) 
	{
        // Create an anonymous inner class extending Parent
        Parent obj = new Parent() 
		{
            // Override the display method
            @Override
            void display() 
			{
                System.out.println("Anonymous inner class display method");
                // Call the new method inside the overridden method
                newMethod();
            }

            // New method specific to the anonymous inner class
            void newMethod() 
			{
                System.out.println("Anonymous inner class specific new method");
            }
        };

        // Call display method
        obj.display();

        // Trying to call newMethod() directly
        // obj.newMethod(); // compilation error
    }
}
/*
Anonymous inner class display method
Anonymous inner class specific new method
*/