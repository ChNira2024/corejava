package com.corejava.streams;
import java.util.List;
import java.util.Optional;

public class RetrieveLastElement_UsingStreamReduceMethod
{
    public static void main(String[] args) 
   {
        List<String> words = List.of("Apple", "Banana", "Cherry");

        Optional<String> lastElement = words.stream().reduce((first, second) -> second);
        lastElement.ifPresent(System.out::println); // Output: Cherry
    }
}
/*
=>Accumulator (first, second) -> second:
Takes two parameters (first and second).
Always returns second, which effectively keeps the last element in the stream.


output:
C:\Users\Niranjana\Desktop\CoreJava\Streams>java RetrieveLastElement_UsingStreamReduceMethod
Cherry

Explanation::-


*/