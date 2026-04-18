package com.corejava.streams;
import java.util.List;
import java.util.ArrayList;

public class RetrieveLastElementFromList_UsingGetMethod 
{
    public static void main(String[] args) 
   {
        List<String> words = new ArrayList<>();
        words.add("Apple");
        words.add("Banana");
        words.add("Cherry");

        String lastElement = words.get(words.size() - 1);
        System.out.println("Last element: " + lastElement);  // Output: Cherry
    }
}
