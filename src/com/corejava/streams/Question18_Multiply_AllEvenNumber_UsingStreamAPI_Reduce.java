package com.corejava.streams;

import java.util.List;

public class Question18_Multiply_AllEvenNumber_UsingStreamAPI_Reduce {

	public static void main(String[] args) {

		List<Integer> listOfNumber = List.of(3, 6, 8, 5, 10, 15, 2);
		int multiplyOfEven = listOfNumber.stream(). filter(n -> n % 2 == 0).reduce(1, (a,b) -> a*b);
		System.out.println("Multiply of even number: " + multiplyOfEven);
	}

}
