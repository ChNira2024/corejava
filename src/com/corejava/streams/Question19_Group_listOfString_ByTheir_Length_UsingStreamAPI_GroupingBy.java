package com.corejava.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Question19_Group_listOfString_ByTheir_Length_UsingStreamAPI_GroupingBy {

	public static void main(String[] args) {

		List<String> words = Arrays.asList("Java", "Stream", "API", "is", "awesome", "and", "power ful");


				// Group by string length
				Map<Integer, List<String>> groupedByLength = words. stream()
				                                      .collect(Collectors.groupingBy(String::length)); //s -> s.length()

				// Print result
				groupedByLength. forEach((length, list) ->
				System.out.println("Length " + length + " -> " + list));
	}

}
