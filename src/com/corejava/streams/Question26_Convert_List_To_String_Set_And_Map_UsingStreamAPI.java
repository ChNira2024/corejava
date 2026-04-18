package com.corejava.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class Question26_Convert_List_To_String_Set_And_Map_UsingStreamAPI {

	public static void main(String[] args) {

		List<String> names = Arrays.asList("Java", "Stream", "API", "Examples");
		
		//Convert to String
		String result = names.stream().collect(Collectors. joining(", ")); // join with comma and space
		System.out.println("String: " + result);
		
		//Convert to Set
		Set<String> nameSet = names.stream().collect(Collectors. toSet());
	    System.out.println("Set: " + nameSet);
	    
	    //Convert to Map
		Map<String, Integer> nameLengthMap = names.stream()
											.collect(Collectors.toMap(
																		name -> name, //key = string
																		String::length // value = string Length

																		));
		System.out.println("Map: " + nameLengthMap);
	}
}
