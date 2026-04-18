package com.corejava.java8;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class PredicateWithCollectionsFiltering_UsingStream {
    public static void main(String[] args) {
        List<String> names = List.of("Alice", "Bob", "Amanda", "John", "Anna");

        // Predicate to check if a name starts with "A"
        Predicate<String> startsWithA = name -> name.startsWith("A");

        // Filter names that start with "A"
        List<String> filteredNames = names.stream()
                                          .filter(startsWithA)
                                          .collect(Collectors.toList());

        // Print result
        System.out.println(filteredNames); // Output: [Alice, Amanda, Anna]
    }
}
