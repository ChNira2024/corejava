package com.corejava.streams;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Question31_Find_UniqueCharacter_FromString_UsingStreamAPI {

	public static void main(String[] args) {

		String str1 = "apple";
		String str2 = "plum";
		
		// Step 1: Convert both strings to Sets of characters
		Set<Character> set1 = str1.chars().mapToObj(c -> (char) c).collect(Collectors.toSet());
		Set<Character> set2 = str2.chars().mapToObj(c -> (char) c).collect(Collectors.toSet());
		
		// Print set1 and set2
		System.out.println("Characters in \"" + str1 + "\": "+ set1);
		System.out.println("Characters in \"" + str2 + "\": "+ set2);
		
		// Step 2: Find characters unique to each string
		Set<Character> uniqueInStr1 = set1.stream()
				                      .filter(ch -> !set2.contains(ch))
				                      .collect(Collectors.toSet());
		Set<Character> uniqueInStr2 = set2.stream()
				                      .filter(ch -> !set1.contains(ch))
				                      .collect(Collectors.toSet());
		
		//Print unique characters in each string
		System.out.println("Unique characters only in \"" + str1 + "\": "+ uniqueInStr1);
		System.out.println("Unique characters only in \"" + str2 + "\": "+ uniqueInStr2);
		
		// Step 3: Combine both sets to get aLL unique characters between the two
		Set<Character> uniqueChars = Stream.concat(uniqueInStr1.stream(), uniqueInStr2.stream())
				                    .collect(Collectors.toSet());
		System.out.println("Unique characters between \"" + str1 + "\" and \"" + str2 + "\": " + uniqueChars);
	}
}

