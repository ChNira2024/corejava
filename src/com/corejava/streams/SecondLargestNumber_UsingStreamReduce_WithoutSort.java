package com.corejava.streams;
import java.util.List;
import java.util.Optional;

public class SecondLargestNumber_UsingStreamReduce_WithoutSort 
{
    public static void main(String[] args) 
   {
        List<Integer> numbers = List.of(10, 20, 4, 45, 99, 99, 45, 33);

        Optional<Integer> secondLargest = numbers.stream()
                                                 .distinct()
                                                 .reduce((first, second) -> second);

        secondLargest.ifPresentOrElse(
            num -> System.out.println("Second largest number: " + num),
            () -> System.out.println("No second largest number found")
        );
    }
}
/*
C:\Users\Niranjana\Desktop\CoreJava\Streams>java SecondLargestNumber_UsingStreamReduce_WithoutSort
Second largest number: 33

Explanation::

Explanation of reduce() in Your Code
The reduce() method in Java 8 Streams is used for reducing a stream of elements into a single result. 
It takes a BinaryOperator (a function that operates on two inputs of the same type) and applies it repeatedly to reduce the stream.
*/