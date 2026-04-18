package com.corejava.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Question05_Count_Each_Element_FromList_UsingStreamAPI_GroupingBy {

	public static void main(String[] args) {

		List<Integer> listOfNumber = List.of(2,5,2,4,9,9,5,1);
		
		//Integer value
		Map<Integer,Long> countMap = listOfNumber.stream()
				                     .collect(Collectors.groupingBy(e->e,Collectors.counting()));

		System.out.println(countMap);
		
		//String value
		List<String> items = Arrays.asList("apple", "banana", "apple", "orange","banana", "apple");
		Map<String,Long> countMap2 = items.stream().collect(Collectors.groupingBy(e->e, Collectors.counting()));
		System.out.println(countMap2);
	}

}
