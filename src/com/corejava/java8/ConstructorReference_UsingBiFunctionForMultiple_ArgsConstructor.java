package com.corejava.java8;

import java.util.function.BiFunction;


public class ConstructorReference_UsingBiFunctionForMultiple_ArgsConstructor 
{
    public static void main(String[] args) 
	{
        // Using lambda expression
        BiFunction<String, Integer, Example> lambda = (name, age) -> new Example(name, age);

        // Using constructor reference
        BiFunction<String, Integer, Example> constructorRef = Example::new; //Example::new replaces the need for a lambda like (name) -> new Example(name,age).

        // Create objects
        Example example1 = lambda.apply("Alice", 30);
        Example example2 = constructorRef.apply("Bob", 25);

        example1.displayDetails(); // Output: Name: Alice, Age: 30
        example2.displayDetails(); // Output: Name: Bob, Age: 25
    }
}
