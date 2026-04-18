/*
=>The Supplier functional interface in Java is part of the java.util.function package and represents a supplier of results.
=>It is a functional interface with a single abstract method that does not take any arguments and returns a result. 
=>The Supplier interface is often used in scenarios where you need to generate or supply values without taking any input.
=>The abstract method in Supplier is get(), which returns a result of type T.

*/
package com.corejava.java8;

import java.util.function.Supplier;

public class SupplierExample {
    public static void main(String[] args) {
        // Supplier to provide a string
        Supplier<String> stringSupplier = () -> "Hello, World!";
        System.out.println(stringSupplier.get()); // Output: Hello, World!

        // Supplier to provide a random number
        Supplier<Double> randomSupplier = () -> Math.random();
        System.out.println(randomSupplier.get()); // Output: A random number

        // Supplier to provide a new instance of a class
        Supplier<MyClass> myClassSupplier = MyClass::new;
        MyClass myClassInstance = myClassSupplier.get();
        System.out.println(myClassInstance.getMessage()); // Output: Hello from MyClass!
    }
}

class MyClass {
    public String getMessage() {
        return "Hello from MyClass!";
    }
}

/*
Explanation::-
String Supplier: Supplier<String> stringSupplier = () -> "Hello, World!"; provides a string value.

Random Number Supplier: Supplier<Double> randomSupplier = () -> Math.random(); provides a random number.

Class Instance Supplier: Supplier<MyClass> myClassSupplier = MyClass::new; provides a new instance of MyClass.
*/