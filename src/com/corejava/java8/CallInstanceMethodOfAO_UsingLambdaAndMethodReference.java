package com.corejava.java8;
import java.util.function.Function;

public class CallInstanceMethodOfAO_UsingLambdaAndMethodReference 
{
    public static void main(String[] args) 
	{
        // Using a lambda expression
        Function<String, String> lambdaFunction = str -> str.toUpperCase();

        // Using a method reference
        Function<String, String> methodRefFunction = String::toUpperCase;

        System.out.println(lambdaFunction.apply("hello")); // Output: HELLO
        System.out.println(methodRefFunction.apply("world")); // Output: WORLD
    }
}

/*
In Java, an arbitrary object method reference refers to an instance method of an unknown (arbitrary) object of a particular class.

Explanation::-Lambda expression is equavalent to 
public String convertToUpper(String str) 
{
    return str.toUpperCase();
}

=>The apply() method is used in Function<T, R>, a functional interface from java.util.function, to apply a transformation to an input and return a result.

Instance Method Reference of an Arbitrary Object of a Particular Type: String::toUpperCase refers to the instance method toUpperCase of the String class.
*/