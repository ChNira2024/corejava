package com.corejava.streams;
import java.util.List;

public class RetrieveEvenNumbersFromList_UsingStream 
{
    public static void main(String[] args) 
    {
        List<Integer> numbers = List.of(10, 15, 20, 25, 30, 35, 40);

        numbers.stream()
               .filter(n -> n % 2 == 0) // Keep only even numbers
               .forEach(System.out::println);

        // Output: 10, 20, 30, 40
    }
}
