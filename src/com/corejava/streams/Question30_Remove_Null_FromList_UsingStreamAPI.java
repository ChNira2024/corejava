package com.corejava.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class Question30_Remove_Null_FromList_UsingStreamAPI {

	public static void main(String[] args) {

		List<String> names = Arrays.asList("Alice", null, "Bob", null, "Charlie");
		List<String> filteredList = names.stream().filter(Objects::nonNull) // keep only non-null elements
									.collect(Collectors.toList());
		
		System.out.println(filteredList);
	}
}
