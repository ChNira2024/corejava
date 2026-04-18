package com.corejava.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Question24_Skip_first_N_Element_FromList_UsingStreamAPI {

	public static void main(String[] args) {

		List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50, 60);

		int n = 2; // number of elements to skip

		List<Integer> result = numbers.stream().skip(n).collect(Collectors.toList());

		System.out.println("After skipping first " + n + " elements: " + result);
		
		
	}
}
