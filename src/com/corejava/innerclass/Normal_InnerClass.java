package com.corejava.innerclass;
class Outer2 {
    private String message = "Hello from the Outer Class!";
    private static String staticMessage = "Hello from Static Outer!";
    private String instanceMessage = "Hello from Instance Outer!";

    // Regular Inner Class
    class Inner {
        void displayMessage() {
            // Accessing outer class's private field
            System.out.println("Accessing: " + message);
        }

        void displayStaticMessage() {
            // Can directly access static members of the outer class
            System.out.println("Accessing: " + staticMessage);
        }

        void displayInstanceMessage() {
            // Directly access instance members of the outer class
            System.out.println("Accessing: " + instanceMessage);
        }
    }
}

public class Normal_InnerClass {
    public static void main(String[] args) {
        // Create an instance of the outer class
        Outer2 outer = new Outer2();

        // Use the outer class instance to create an inner class instance
        Outer2.Inner inner = outer.new Inner();

        // Call methods on the inner class instance
        inner.displayMessage();
        inner.displayStaticMessage();
        inner.displayInstanceMessage();
    }
}
/*Accessing: Hello from the Outer Class!
Accessing: Hello from Static Outer!
Accessing: Hello from Instance Outer!
*/