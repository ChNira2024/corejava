package com.corejava.java8;

@FunctionalInterface
interface Greeting2 {
    void sayHello();
}

public class FI_WithLambda2 {
    public static void main(String[] args) {
        // Using Lambda Expression to implement Greeting
        Greeting2 greeting = () -> System.out.println("Hello, World!");

        greeting.sayHello(); // Output: Hello, World!
    }
}
