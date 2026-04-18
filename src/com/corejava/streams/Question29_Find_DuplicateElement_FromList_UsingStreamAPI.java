package com.corejava.streams;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Question29_Find_DuplicateElement_FromList_UsingStreamAPI {

	public static void main(String[] args) {

		List<String> list = Arrays.asList("apple", "banana", "apple", "orange", "banana", "mango");
				
		Set<String> duplicates = list.stream().filter(item -> Collections. frequency(list, item) > 1)
								.collect(Collectors.toSet());
		System.out.println("Duplicate elements: " + duplicates);
	}
}
