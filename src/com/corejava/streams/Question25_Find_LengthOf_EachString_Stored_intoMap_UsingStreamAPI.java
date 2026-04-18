package com.corejava.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Question25_Find_LengthOf_EachString_Stored_intoMap_UsingStreamAPI {

	public static void main(String[] args) {

		List<String> words = Arrays.asList("Java", "Stream", "API", "Examples");
		Map<String, Integer> wordLengthMap = words.stream()
											.collect(Collectors.toMap(
																		word -> word, //key = string
																		String::length // value = string Length

																		));

		System.out.println(wordLengthMap);
	}
}
