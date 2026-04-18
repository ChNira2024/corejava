package com.corejava.streams;

import java.util.Arrays;
import java.util.Comparator;

public class Question39_Find_Longest_Shortest_Word_InSentence_UsingStreamAPI {

	public static void main(String[] args) {

		String sentence = "Stream API makes Java powerful and expressive";
		
		// Split sentence into words
		String[] words = sentence.split("\\s+");
		
		// Find longest word
		String longest = Arrays.stream(words).max(Comparator.comparingInt(String::length)).orElse("");
		System.out.println("Longest word: " + longest);
		
		// Find shortest word
		String shortest = Arrays.stream(words).min(Comparator.comparingInt(String::length)).orElse("");
		System.out.println("Shortest word: " + shortest);
	}
}

