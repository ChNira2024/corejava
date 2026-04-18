package com.corejava.java8;
import java.util.List;
import java.util.stream.Collectors;

public class UpperCaseString_UsingLambdaWithStreamMapMethod
{
    public static void main(String[] args) 
    {
        List<String> names = List.of("Alice", "Bob", "Charlie");

        // Using lambda inside map()
        List<String> upperCaseNames = names.stream()
                                           .map(name -> name.toUpperCase()) // Inline lambda
                                           .collect(Collectors.toList());

        System.out.println(upperCaseNames); // Output: [ALICE, BOB, CHARLIE]
    }
}
