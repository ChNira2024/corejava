package com.corejava.streams;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Question05a_Count_Each_Character_FromString_UsingStreamAPI {

	public static void main(String[] args) {

		String input = "banana";
		
		// Count occurrences of each character
		Map<Character, Long> charCount = input.chars() // IntStream of Unicode values
											  .mapToObj(c -> (char) c) // Convert int to Character
											  .collect(Collectors.groupingBy(
																		  Function.identity(), //Group by character
																		  Collectors.counting()// Count occurrences

																		  ));


		// Print the result
		charCount. forEach((ch, count) -> System.out.println(ch + " : " + count));
	}

}
