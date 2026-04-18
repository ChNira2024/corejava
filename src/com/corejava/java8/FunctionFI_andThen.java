package com.corejava.java8;
import java.util.function.Function;

public class FunctionFI_andThen 
{
    public static void main(String[] args) 
	{
        // Function to calculate the square of a number
        Function<Integer, Integer> square = number -> number * number;

        // Function to double a number
        Function<Integer, Integer> doubleIt = number -> number * 2;

        // Combine functions using andThen
        Function<Integer, Integer> squareThenDouble = square.andThen(doubleIt);

        System.out.println(squareThenDouble.apply(3)); // Output: (3^2)*2 = 18
    }
}

/*
=>andThen : The first function is applied first and then its result is passed to the second function.
*/