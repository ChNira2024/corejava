package com.corejava.streams;
import java.util.stream.IntStream;

public class SumOfDigitsOfaNumber_UsingStreamMapToInt 
{
    public static void main(String[] args) 
   {
        int number = 12345;

        int sum = String.valueOf(number)  // Convert number to String
                        .chars()          // Convert to IntStream of characters
                        .map(Character::getNumericValue) // Convert char to int
                        .sum();           // Sum all digits

        System.out.println("Sum of digits: " + sum);  // Output: 15
    }
}

/*
C:\Users\Niranjana\Desktop\CoreJava\Streams>java SumOfDigitsOfaNumber_UsingStreamMapToInt
Sum of digits: 15

*/