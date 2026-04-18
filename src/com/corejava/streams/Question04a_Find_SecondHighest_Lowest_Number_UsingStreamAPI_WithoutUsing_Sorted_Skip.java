package com.corejava.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Question04a_Find_SecondHighest_Lowest_Number_UsingStreamAPI_WithoutUsing_Sorted_Skip {

	public static void main(String[] args) {

		List<Integer> numbers = Arrays.asList(10, 25, 7, 89, 56, 25, 7);

		List<Integer> sortedList = numbers.stream().distinct()
		                         .sorted() //Sorts the list in ascending order.
		                         .collect(Collectors. toList());//Access using index:

		System.out.println("Sorted list (distinct): " + sortedList);
		
		//Find second lowest
		int secondLowest = sortedList.get(1);
		System.out.println("Second Lowest: " + secondLowest);
		
		// Find second highest
		int secondHighest = sortedList.get(sortedList.size() - 2);
		System.out.println("Second Highest: " + secondHighest);
		
	}

}
//get(1) -> 2nd smallest (since index starts at 0).
//get(size - 2) -> 2nd largest (second from the last element)