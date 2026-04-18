package com.corejava.java8;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class UpperCaseString_UsingFunctionFIWithStreamMapMethod
{
    public static void main(String[] args) 
	{
        List<String> names = List.of("Alice", "Bob", "Charlie");

	System.out.println("Strings are : "+names);

        // Function to convert names to uppercase
        Function<String, String> toUpperCase = String::toUpperCase;

        // Use Stream API to apply the Function
        List<String> upperCaseNames = names.stream()
                                           .map(toUpperCase)
                                           .collect(Collectors.toList());

        System.out.println("String are in UpperCase : "+upperCaseNames); // Output: [ALICE, BOB, CHARLIE]
    }
}
