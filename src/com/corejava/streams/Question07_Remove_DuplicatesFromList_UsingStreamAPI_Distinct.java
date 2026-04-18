package com.corejava.streams;
import java.util.List;
import java.util.stream.Collectors;

public class Question07_Remove_DuplicatesFromList_UsingStreamAPI_Distinct 
{
    public static void main(String[] args) 
   {
        List<String> words = List.of("Apple", "Banana", "Apple", "Cherry", "Banana");

        List<String> uniqueWords = words.stream()
                                        .distinct()
                                        .collect(Collectors.toList());

        System.out.println(uniqueWords); // Output: [Apple, Banana, Cherry]
    }
}

/*
C:\Users\Niranjana\Desktop\CoreJava\Streams>java RemoveDuplicatesFromList_UsingStreamDistinct
[Apple, Banana, Cherry]


*/