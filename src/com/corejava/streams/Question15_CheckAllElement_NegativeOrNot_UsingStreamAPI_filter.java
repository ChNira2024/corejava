package com.corejava.streams;

import java.util.List;
import java.util.stream.Collectors;

public class Question15_CheckAllElement_NegativeOrNot_UsingStreamAPI_filter {

	public static void main(String[] args) {

		List<Integer> listOfNumber = List.of(2,5,2,4, 8,9,9,5,1);
		
		List<Integer> negativeNumbers = listOfNumber.stream()
				.filter(n -> n < 0)
				.collect(Collectors.toList());
				System.out.println("Negative numbers: " + negativeNumbers);

	}

}

