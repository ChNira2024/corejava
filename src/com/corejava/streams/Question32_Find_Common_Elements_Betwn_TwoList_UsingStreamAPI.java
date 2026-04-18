package com.corejava.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Question32_Find_Common_Elements_Betwn_TwoList_UsingStreamAPI {

	public static void main(String[] args) {

		List<String> list1 = Arrays.asList("apple", "banana", "mango", "orange");
		List<String> list2 = Arrays.asList("banana", "grape", "orange", "apple");
		
		// Find common elements
		List<String> common = list1.stream(). filter(list2::contains).collect(Collectors.toList());
		System.out.println("Common elements: " + common);
	}
}

//List<String> common = list1.stream()filter(element -> list2.contains(element)).collect(Collectors.toList());