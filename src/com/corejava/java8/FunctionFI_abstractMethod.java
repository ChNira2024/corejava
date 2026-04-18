/*

***Function FI ****
=====================
=>In Java, a Function is a functional interface introduced in Java 8 as part of the java.util.function package. 
=>It represents  a function that takes one input of type T that returns a a result of type R. Function are commonly used for "transformations or mapping operations".
=>The abstract method in Function is "R apply(T t)", which takes an argument of type T and returns a boolean.
=>Function are commonly used in lambda expressions and method references to transform data.
note:Function FI is one an abstract method i.e apply(T t) and two default method i.e andThen() and compose() method

syntax::
{
    R apply(T t);
}
T: The type of the input to the function.
R: The type of the result produced by the function.

=>andThen : The first function is applied first and then its result is passed to the second function.
=>compose: The second function is applied first and then its result is passed to the first function.
*/
package com.corejava.java8;

import java.util.function.Function;

public class FunctionFI_abstractMethod
{
    public static void main(String[] args) 
	{
        // Function to convert a string to its length
        Function<String, Integer> stringLength = str -> str.length();

        // Apply the function
        System.out.println(stringLength.apply("Hello")); // Output: 5
        System.out.println(stringLength.apply("Java"));  // Output: 4

        // Function to square a number
        Function<Integer, Integer> square = num -> num * num;

        // Apply the function
        System.out.println(square.apply(5)); // Output: 25
        System.out.println(square.apply(10)); // Output: 100
    }
}
