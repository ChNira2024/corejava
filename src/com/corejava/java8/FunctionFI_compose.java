package com.corejava.java8;
import java.util.function.Function;

public class FunctionFI_compose
{
    public static void main(String[] args) 
	{
        // Function to calculate the square of a number
        Function<Integer, Integer> square = number -> number * number;

        // Function to double a number
        Function<Integer, Integer> doubleIt = number -> number * 2;

        // Combine functions using compose
        Function<Integer, Integer> doubleThenSquare = square.compose(doubleIt);

        System.out.println(doubleThenSquare.apply(3)); // Output: (3*2)*6 = 36
    }
}

/*
=>compose: The second function is applied first and then its result is passed to the first function.
*/