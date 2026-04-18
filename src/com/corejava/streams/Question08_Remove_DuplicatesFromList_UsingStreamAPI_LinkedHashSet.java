package com.corejava.streams;

import java.util.List;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class Question08_Remove_DuplicatesFromList_UsingStreamAPI_LinkedHashSet
{
    public static void main(String[] args)
    {
        List<String> words = List.of("Apple", "Banana", "Apple", "Cherry", "Banana");

        Set<String> uniqueWords = words.stream()
                .collect(Collectors.toCollection(LinkedHashSet::new));

        System.out.println(uniqueWords); // [Apple, Banana, Cherry]
    }
}

/*
Explanation::If you want order preservation while using a Set, use LinkedHashSet.
*/