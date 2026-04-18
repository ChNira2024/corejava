package com.corejava.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Question36_Find_Word_startingWith_SpecificCharacter_UsingStreamAPI {

	public static void main(String[] args) {

		String sentence = "apple banana apricot mango avocado berry";
		char target = 'a'; // specific letter
		
		// Step 1: Split sentence into words and filter
		List<String> wordsStartingWithA = Arrays.stream(sentence.split("\\s+"))
												. filter(word -> word.startsWith(String.valueOf(target)))
												.collect(Collectors.toList());
		// Step 2: Print result
		System.out.println("Words starting with '" + target + "':"+wordsStartingWithA);
	}
}

