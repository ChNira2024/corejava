package com.corejava.java8;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class PredicateWithCollectionsFiltering_UsinfForLoop
{
    public static void main(String[] args) 
	{
        List<String> names = List.of("Alice", "Bob", "Amanda", "John", "Anna");

        // Predicate to filter names starting with 'A'
        Predicate<String> startsWithA = name -> name.startsWith("A");

        // Use the predicate to filter the list
        List<String> filteredNames = filterNames(names, startsWithA);

        System.out.println(filteredNames); // Output: [Alice, Amanda, Anna]
    }

    public static List<String> filterNames(List<String> names, Predicate<String> condition) 
	{
        List<String> result = new ArrayList<>();
        for (String name : names) 
		{
            if (condition.test(name)) 
			{
                result.add(name);
            }
        }
        return result;
    }
}

/*
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class PredicateWithCollectionsFiltering_UsinStream {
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
*/
