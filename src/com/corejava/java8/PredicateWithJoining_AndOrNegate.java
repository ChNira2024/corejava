/*
predicate joining::-
====================
In Java, you can join multiple predicates using logical operators like and, or, and negate. 
This allows you to combine multiple conditions into a single predicate.

negate(): makes condition reverse means if true in input then result is its reverse i.e false

*/
package com.corejava.java8;

import java.util.function.Predicate;
public class PredicateWithJoining_AndOrNegate 
{
    public static void main(String[] args) 
	{
        Predicate<String> startsWithA = str -> str.startsWith("A");
        Predicate<String> hasLengthFive = str -> str.length() == 5;

        // Combine predicates using 'and'
        Predicate<String> startsWithAAndHasLengthFive = startsWithA.and(hasLengthFive);

        // Combine predicates using 'or'
        Predicate<String> startsWithAOrHasLengthFive = startsWithA.or(hasLengthFive);

        // Negate a predicate
        Predicate<String> doesNotStartWithA = startsWithA.negate();

        // Test the predicates
        System.out.println(startsWithAAndHasLengthFive.test("Apple")); // Output: true
        System.out.println(startsWithAOrHasLengthFive.test("Hello")); // Output: true
        System.out.println(doesNotStartWithA.test("Banana"));         // Output: true
    }
}
