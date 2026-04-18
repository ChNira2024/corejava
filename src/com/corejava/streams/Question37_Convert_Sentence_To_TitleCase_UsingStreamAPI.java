package com.corejava.streams;

import java.util.Arrays;
import java.util.stream.Collectors;

public class Question37_Convert_Sentence_To_TitleCase_UsingStreamAPI {

	public static void main(String[] args) {

		String sentence = "hello world from stream api";
		
		// Convert each word to Title Case
		String titleCase = Arrays.stream(sentence. split("\\s+"))
								.map(word -> word. substring(0, 1). toUpperCase() + word
								.substring(1). toLowerCase())
								.collect(Collectors.joining(" "));
		System.out.println("Title Case: " + titleCase);
	}
}

//Convert sentence to title case using Streams api
//meaning the first letter of every word is uppercase, and rest are lowercase.