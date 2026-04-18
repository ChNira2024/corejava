package com.corejava.streams;

import java.util.Comparator;
import java.util.List;

public class Question04_Find_SecondHighestNumber_UsingStreamAPI_Sorted_Limit_Skip_findFirst {

	public static void main(String[] args) {

		List<Integer> listOfNumber = List.of(2,5,2,4,9,9,5,1);

		//1st way
		Integer secondHighestNumber = listOfNumber.stream().distinct()
		                              .sorted(Comparator . reverseOrder())
		                              .limit(3).skip(1).findFirst()
		                              .orElseThrow(() -> new RuntimeException("No second highest element"));
		System.out.println("second highest: "+secondHighestNumber);
	}

}
