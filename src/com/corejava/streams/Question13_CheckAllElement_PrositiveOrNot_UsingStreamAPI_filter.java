package com.corejava.streams;

import java.util.List;

public class Question13_CheckAllElement_PrositiveOrNot_UsingStreamAPI_filter {

	public static void main(String[] args) {

		List<Integer> listOfNumber = List.of(2,5,2,4, 8,9,9,5,1);
		
		//Integer value-1st way
		boolean isPositiveNUmber = listOfNumber.stream().filter(n -> n > 0).count() == listOfNumber.size();
		System.out.println("Is Positive Number: "+isPositiveNUmber);

	}

}

