package com.corejava.streams;
public class SumOfDigitsOfaNumber_UsingWithoutStream 
{
    public static void main(String[] args) 
   {
        int number = 4567, sum = 0;

        while (number != 0) {
            sum += number % 10;  // Get last digit
            number /= 10;        // Remove last digit
        }

        System.out.println("Sum of digits: " + sum);  // Output: 22
    }
}

/*
C:\Users\Niranjana\Desktop\CoreJava\Streams>java SumOfDigitsOfaNumber_UsingWithoutStream
Sum of digits: 22

*/