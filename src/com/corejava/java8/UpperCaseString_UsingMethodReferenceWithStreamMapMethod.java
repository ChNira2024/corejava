package com.corejava.java8;
import java.util.List;
import java.util.stream.Collectors;

public class UpperCaseString_UsingMethodReferenceWithStreamMapMethod
{
    public static void main(String[] args) {
        List<String> names = List.of("Alice", "Bob", "Charlie");

        // Using method reference directly
        List<String> upperCaseNames = names.stream()
                                           .map(String::toUpperCase) // Direct method reference
                                           .collect(Collectors.toList());

        System.out.println(upperCaseNames); // Output: [ALICE, BOB, CHARLIE]
    }
}
