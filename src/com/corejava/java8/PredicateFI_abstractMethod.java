/*
***Predicates FI ****
=====================
=>In Java, a Predicate is a functional interface introduced in Java 8 as part of the java.util.function package. 
=>It represents a single argument function that returns a boolean value (true or false). 
=>Predicates are commonly used for "filtering or matching conditions".
=>The abstract method in Predicate is "boolean test(T t)", which takes an argument of type T and returns a boolean.
=>Predicates are commonly used in lambda expressions and method references.

syntax:
@FunctionalInterface
public interface Predicate<T> 
{
    boolean test(T t);
}

*/
package com.corejava.java8;

import java.util.function.Predicate;
public class PredicateFI_abstractMethod 
{
    public static void main(String[] args)
	{
        // Predicate to check if a number is greater than 10
        Predicate<Integer> isGreaterThanTen = number -> number > 10;

        // Test the predicate
        System.out.println(isGreaterThanTen.test(5));  // Output: false
        System.out.println(isGreaterThanTen.test(15)); // Output: true

        // Predicate to check if a string is not empty
        Predicate<String> isNotEmpty = str -> str != null && !str.isEmpty();

        // Test the predicate
        System.out.println(isNotEmpty.test(""));       // Output: false
        System.out.println(isNotEmpty.test("Hello"));  // Output: true
    }
}



