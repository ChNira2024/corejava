package com.corejava.streams;

import java.util.stream.Collectors;

public class Question40_Extract_Digit_Number_FromString_UsingStreamAPI {

	public static void main(String[] args) {

		String str = "a1b2c3d4e5";
		String digits = str.chars() // IntStream of characters
							.mapToObj(c -> (char) c) // Convert to Character
							.filter(Character::isDigit) // Keep only digits
							.filter(ch -> Character.isDigit(ch))
							.map(String::valueOf) // Convert to String
							.collect(Collectors. joining()); // Join into one string
		System.out.println("Digits: " + digits);
		
		String letter = str.chars() // IntStream of characters
							.mapToObj(c -> (char) c) // Convert to Character
							.filter(Character:: isLetter) // Keep only Letter
							.map(String::valueOf) // Convert to String
							.collect(Collectors.joining()); // Join into one string
		System.out.println("Letter: " + letter);
	}
}

