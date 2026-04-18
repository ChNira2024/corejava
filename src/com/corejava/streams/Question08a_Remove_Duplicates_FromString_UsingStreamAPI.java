package com.corejava.streams;

import java.util.List;
import java.util.stream.Collectors;

public class Question08a_Remove_Duplicates_FromString_UsingStreamAPI
{
    public static void main(String[] args)
    {
    	String input = "banana";
    	
    	// Find distinct characters
    	List<Character> distinctChars = input.chars() // IntStream of Unicode code
    									.mapToObj(c -> (char) c) // Convert int to Character
								    	.distinct() // Remove duplicates
								    	.collect(Collectors. toList()); // Collect to List
    	System.out.println("Distinct Characters: " + distinctChars);
    }
}

/*
*/