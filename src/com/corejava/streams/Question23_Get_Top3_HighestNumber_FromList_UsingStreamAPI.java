package com.corejava.streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Question23_Get_Top3_HighestNumber_FromList_UsingStreamAPI {

	public static void main(String[] args) {

		List<Integer> numbers = Arrays.asList(5, 9, 2, 8, 3, 10, 7, 6);


		//1st way
		List<Integer> top3 = numbers.stream()
				             .sorted(Comparator.reverseOrder()) // sort in descending order
				             .limit(3)
				             .collect(Collectors.toList());

		// collect into a List
		System.out.println("Top 3 highest numbers: " + top3);
		
		//2nd way
		List<Integer> topp3 = numbers.stream()
				              .sorted(Comparator.comparingInt(Integer :: intValue).reversed())
				              .limit(3)
				              .collect(Collectors.toList());
		// collect into a List
		System.out.println("Top 3 highest numbers: " + topp3);
		
		
	}
}
