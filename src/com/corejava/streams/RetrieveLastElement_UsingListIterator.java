package com.corejava.streams;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

public class RetrieveLastElement_UsingListIterator
{
    public static void main(String[] args) 
    {
        List<String> words = new LinkedList<>(List.of("Apple", "Banana", "Cherry"));

        ListIterator<String> iterator = words.listIterator(words.size());
        String lastElement = iterator.previous();
        
        System.out.println("Last element: " + lastElement);  // Output: Cherry
    }
}
