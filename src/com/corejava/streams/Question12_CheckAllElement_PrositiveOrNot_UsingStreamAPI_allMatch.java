package com.corejava.streams;

import java.util.List;

public class Question12_CheckAllElement_PrositiveOrNot_UsingStreamAPI_allMatch {

	public static void main(String[] args) {

		List<Integer> listOfNumber = List.of(2,5,2,4, 8,9,9,5,1);
		
		//Integer value-1st way
		boolean isPositiveNUmber = listOfNumber.stream().allMatch(n-> n > 0);
		System.out.println("Is Positive Number: "+isPositiveNUmber);

	}

}

