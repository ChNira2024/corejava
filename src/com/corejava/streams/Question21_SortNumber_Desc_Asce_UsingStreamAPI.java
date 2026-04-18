package com.corejava.streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Question21_SortNumber_Desc_Asce_UsingStreamAPI {

	public static void main(String[] args) {

		List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50);

		// Ascending order
		List<Integer> ascending = numbers.stream().sorted().collect(Collectors.toList());

		// Descending order
		List<Integer> descending = numbers.stream().sorted(Comparator.reverseOrder()).collect(Collectors. toList());

		System.out.println("Original List: " + numbers);
		System.out.println("Ascending Order: " + ascending);
		System.out.println("Descending Order: " + descending);
	}
}
