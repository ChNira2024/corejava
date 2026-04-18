/*
=>In Java, constructor reference is a type of method reference introduced in Java 8, which is used to refer to a constructor of a class.
=>It is used to create instances of a class.
=>Constructor references work with functional interfaces like Supplier, Function, or any interface with a method that matches the constructor signature.
=>The syntax for a constructor reference is "ClassName::new"

When to Use Constructor Reference ::-
=====================================
When you want to create objects using a functional interface.
When you can replace a lambda expression that calls a constructor with a more concise reference.

*/
package com.corejava.java8;

import java.util.function.Supplier;


public class ConstructorReference_UsingSupplierForNon_ArgsConstructor
{
    public static void main(String[] args) 
	{
        // Using lambda expression
        Supplier<Example> lambda = () -> new Example();

        // Using constructor reference
        Supplier<Example> constructorRef = Example::new; //Example::new replaces the need for a lambda like () -> new Example().

        // Create objects
        lambda.get(); // Output: Example object created!
        constructorRef.get(); // Output: Example object created!
		
	// Creating instances
        Example instance1 = lambda.get();
        Example instance2 = constructorRef.get();

        // Printing messages
        System.out.println(instance1.getMessage()); // Output: Example object created!
        System.out.println(instance2.getMessage()); // Output: Example object created!
    }
}

/*
Explanation :-
=============
=>Supplier Interface: The Supplier interface is a functional interface that represents a supplier of results. 
It has a single abstract method get() that returns a result.
=>Lambda Expression: Supplier<Example> lambda = () -> new Example(); creates an instance of 
 using a lambda expression.
=>Constructor Reference: Supplier<Example> constructorRef = Example::new; creates an instance of 
Example using a constructor reference.
=>Creating Instances: Both lambda.get() and constructorRef.get() create new instances of Example.
=>Output: The program prints the message from the constructor of Example.

*/