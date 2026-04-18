package com.corejava.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Question22_Convert_UpperCase_LowerCase_UsingStreamAPI {

	public static void main(String[] args) {

		List<String> names = Arrays.asList("Niranjan", "Ravi", "Kiran", "Priya");
		List<String> upperCaseNames = names.stream()
				                     .map(String :: toUpperCase) //.map(name -> name.toUpperCase())
		                             .collect(Collectors.toList());
		System.out.println("Uppercase: " + upperCaseNames);
		
		List<String> lowerCaseNames = names.stream()
				                      .map(String :: toLowerCase) // convert each string to Low
				                      .collect(Collectors.toList());
		System.out.println("Lowercase: " + lowerCaseNames);
	}
}
