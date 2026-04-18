package com.corejava.streams;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Question06_Remove_DuplicatesFromList_UsingStreamAPI_CollectorsToSet 
{
    public static void main(String[] args) 
    {
        List<String> words = List.of("Apple", "Banana", "Apple", "Cherry", "Banana");

        Set<String> uniqueWords = words.stream()
                                       .collect(Collectors.toSet());

        System.out.println(uniqueWords); // Output: [Banana, Cherry, Apple] (Order may vary)
    }
}
/*
Explanation::If order is not important, converting to a Set removes duplicates.

output::// Output: [Banana, Cherry, Apple] (Order may vary)
*/