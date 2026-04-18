package com.corejava.streams;
import java.util.List;
import java.util.Optional;

public class RetrieveLastElement_UsingStreamSkip
{
    public static void main(String[] args) 
   {
        List<String> words = List.of("Apple", "Banana", "Cherry");

        Optional<String> lastElement = words.stream()
                                            .skip(words.size() - 1)
                                            .findFirst();

        lastElement.ifPresent(System.out::println); // Output: Cherry
    }
}

/*
=>The .skip(n) method in Java skips the first n elements in a stream and returns the rest.
=>.skip(words.size() - 1):-.skip(3 - 1) → .skip(2), so it skips the first two elements:Remaining stream: ["Cherry"]
=>.findFirst()::-Since "Cherry" is the only element left, findFirst() returns "Cherry".
=>lastElement.ifPresent(System.out::println); means If Optional contains a value, it prints "Cherry".
If the list were empty, findFirst() would return Optional.empty() and print nothing.


output: Cherry
*/