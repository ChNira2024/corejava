package com.corejava.java8;

import java.util.function.Function;


public class ConstructorReference_UsingFunctionForSingle_ArgsConstructor 
{
    public static void main(String[] args) {
        // Using lambda expression
        Function<String, Example> lambda = (msg) -> new Example(msg);

        // Using constructor reference
        Function<String, Example> constructorRef = Example::new; //Example::new replaces the need for a lambda like (msg) -> new Example(msg).

        // Create objects
        Example example1 = lambda.apply("Hello from Lambda!");
        Example example2 = constructorRef.apply("Hello from Constructor Reference!");

        example1.displayMessage(); // Output: Message: Hello from Lambda!
        example2.displayMessage(); // Output: Message: Hello from Constructor Reference!
    }
}
