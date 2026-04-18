package com.corejava.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Question27_Merge_MultipleList_Into_SingleList_UsingStreamAPI {

	public static void main(String[] args) {

		List<String> list1 = Arrays.asList("A", "B", "C");
		List<String> list2 = Arrays.asList("D", "E");
		List<String> list3 = Arrays.asList("F", "G", "H");
		// Merge all lists into one
		List<String> mergedList = Stream.of(list1, list2, list3) // Stream<List<String>>
								  .flatMap(List::stream) // Flatten into Stream<String>
		                          .collect(Collectors.toList());
		System.out.println("Merged List: " + mergedList);	}
}
