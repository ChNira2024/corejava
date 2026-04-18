package com.corejava.streams;
import java.util.ArrayList;
import java.util.List;

public class RemoveEvenNumber_UsingRemoveIf
{
    public static void main(String[] args) 
   {
        List<Integer> numbers = new ArrayList<>(List.of(10, 15, 20, 25, 30, 35, 40));

        numbers.removeIf(n -> n % 2 != 0); // Remove odd numbers

        System.out.println(numbers); // Output: [10, 20, 30, 40]
    }
}

/*
C:\Users\Niranjana\Desktop\CoreJava\Streams>java RemoveEvenNumber_UsingRemoveIf
[10, 20, 30, 40]

*/