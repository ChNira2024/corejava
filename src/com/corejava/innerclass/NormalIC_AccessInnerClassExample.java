package com.corejava.innerclass;
class Outer3 {
    private String message = "Hello from Outer Class!";

    // Regular Inner Class
    class Inner 
	{
        void displayMessage() 
		{
            System.out.println("Inner Class Message: " + message);
        }
    }

    // Static Method in Outer Class(Accessing Inner Class Code from the Static Area of Outer Class.)
    static void accessInnerFromStaticArea() 
	{
        Outer3 outer = new Outer3(); // Create an instance of the outer class
        Inner inner = outer.new Inner(); // Use outer instance to create inner instance
        inner.displayMessage();
    }

    // Instance Method in Outer Class(Accessing Inner Class Code from the Instance Area of Outer Class.)
    void accessInnerFromInstanceArea() 
	{
        Inner inner = this.new Inner(); // Directly use 'this' to create an inner instance
        inner.displayMessage();
    }
}

public class NormalIC_AccessInnerClassExample 
{
    public static void main(String[] args) 
	{
        // Accessing Outer Class method from Static Area
        System.out.println("Accessing Inner Class from Static Area:");
        Outer3.accessInnerFromStaticArea();

        // Accessing Outer Class method from Instance Area
        System.out.println("\nAccessing Inner Class from Instance Area:");
        Outer3 outer = new Outer3(); 
        outer.accessInnerFromInstanceArea();

        // Accessing Inner Class method from Outside of Outer Class
        System.out.println("\nAccessing Inner Class from Outside of Outer Class:");
        Outer3.Inner inner = outer.new Inner(); // Create inner instance using outer instance
        inner.displayMessage(); //new Outer().new Inner().displayMessage();
    }
}
/*
Accessing Inner Class from Static Area:
Inner Class Message: Hello from Outer Class!

Accessing Inner Class from Instance Area:
Inner Class Message: Hello from Outer Class!

Accessing Inner Class from Outside of Outer Class:
Inner Class Message: Hello from Outer Class!

*/