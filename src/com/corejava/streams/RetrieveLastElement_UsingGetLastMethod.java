package com.corejava.streams;
import java.util.List;

public class RetrieveLastElement_UsingGetLastMethod
{
    public static void main(String[] args) 
    {
        List<String> words = List.of("Apple", "Banana", "Cherry");

        //String lastElement = words.getLast();  //in java21
        String lastElement = words.get(words.size() - 1);

        System.out.println("Last element: " + lastElement); // Output: Cherry
    }
}

/*
getLast() method comes in java 21v

output:
C:\Users\Niranjana\Desktop\CoreJava\Streams>java RetrieveLastElementFromList_UsingGetMethod
Last element: Cherry
*/