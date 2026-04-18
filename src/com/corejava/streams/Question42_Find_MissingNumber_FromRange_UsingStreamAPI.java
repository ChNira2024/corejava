package com.corejava.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Question42_Find_MissingNumber_FromRange_UsingStreamAPI {

	public static void main(String[] args) {

		List<Integer> numbers = Arrays.asList(1, 2, 4, 6, 7, 10); // given numbers
		int start = 1;
		int end = 10;

		// Find missing numbers in range [start, end]
		List<Integer> missing = IntStream.rangeClosed(start, end)
										.filter(n -> !numbers.contains(n)) // keep numbers not in List
										.boxed()// convert Intstream + Stream<Integer>
										.collect(Collectors.toList());
		System.out.println("Missing numbers: " + missing);
	}
}

