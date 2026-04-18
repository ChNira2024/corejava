package com.corejava.streams;
import java.util.List;
import java.util.Optional;

public class FindSecondLargestNumber_UsingStreamSortAndSkip 
{
    public static void main(String[] args) {
        List<Integer> numbers = List.of(10, 20, 4, 45, 99, 99, 45, 33);

        Optional<Integer> secondLargest = numbers.stream()
                                                 .distinct() // Remove duplicates
                                                 .sorted((a, b) -> b - a) // Sort in descending order
                                                 .skip(1) // Skip the first (largest) number
                                                 .findFirst(); // Get the second largest

        secondLargest.ifPresentOrElse(
            num -> System.out.println("Second largest number: " + num),
            () -> System.out.println("No second largest number found")
        );
    }
}
/*
C:\Users\Niranjana\Desktop\CoreJava\Streams>java FindSecondLargestNumber_UsingStreamSortAndSkip
Second largest number: 45
*/