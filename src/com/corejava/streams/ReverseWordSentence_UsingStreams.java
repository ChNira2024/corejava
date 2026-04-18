package com.corejava.streams;
import java.util.Arrays;
import java.util.stream.Collectors;

public class ReverseWordSentence_UsingStreams 
{
    public static void main(String[] args) 
   {
        String sentence = "Hello World from Java";
        System.out.println(reverseEachWord(sentence));
    }

    public static String reverseEachWord(String sentence) 
    {
        return Arrays.stream(sentence.split(" ")).map(word -> new StringBuilder(word).reverse().toString()).collect(Collectors.joining(" ")); 
    }
}

/*
String reversedSentence = Arrays.stream(sentence.split(" "))
                .map(word -> new StringBuilder(word).reverse().toString())
                .collect(Collectors.joining(" "));

        System.out.println(reversedSentence);
*/
/*
=>sentence.split(" ")
Splits the sentence into an array of words based on spaces.
=>Arrays.stream(sentence.split(" "))
Converts the array into a Stream. A Stream is a sequence of elements that supports various operations like filtering, mapping, and reduction.
This allows us to process each word efficiently.
=>.map(word -> new StringBuilder(word).reverse().toString())
map() applies a function to each word in the stream.
We use StringBuilder(word).reverse() to reverse each word.
=>.collect(Collectors.joining(" "))
Collectors.joining(" ") merges the reversed words back into a single string with spaces.

=>In Java Streams, the map() function is used to transform each element of a stream. It applies a function to every element and returns a new stream containing the transformed elements.
=>word -> new StringBuilder(word).reverse().toString()

For each word in the stream, a new StringBuilder is created.
reverse() is called to reverse the characters.
toString() converts the reversed StringBuilder back to a String.
Transformed Output

Input Stream: ["Hello", "World", "from", "Java"]
After map(): ["olleH", "dlroW", "morf", "avaJ"]


*/