package com.corejava.streams;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Question38_Sort_Words_Alphabetically_InSentence_UsingStreamAPI {

	public static void main(String[] args) {

		String sentence = "banana apple mango orange grape";
		
		// Step 1: Split sentence into words
		List<String> sortedWords = Stream.of(sentence.split("\\s+")) // split by space
									     .sorted() // sort alphabetically
		                                 .collect(Collectors.toList()); // collect into list
		// Step 2: Print result
		System.out.println("Sorted words: " + sortedWords);
	}
}

