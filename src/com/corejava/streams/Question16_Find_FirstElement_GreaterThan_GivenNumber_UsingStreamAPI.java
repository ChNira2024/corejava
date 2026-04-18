package com.corejava.streams;

import java.util.List;
import java.util.Optional;

public class Question16_Find_FirstElement_GreaterThan_GivenNumber_UsingStreamAPI {

	public static void main(String[] args) {

		List<Integer> listOfNumber = List.of(2,5,2, -4, 8,9, 13,5,1);
		int givenNumber = 10;
		
		Optional<Integer> result = listOfNumber. stream()
		                           . filter(n -> n > givenNumber) // filter numbers greater than givenNumber
		                           .findFirst(); // get the first one

		if (result.isPresent()) 
		{
		System.out.println("First element greater than " + givenNumber + " : "+ result.get());
		} else {
		System.out.println("No element greater than " + givenNumber);
		}
		
	}

}
