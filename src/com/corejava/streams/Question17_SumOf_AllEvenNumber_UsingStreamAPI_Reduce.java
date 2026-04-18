package com.corejava.streams;

import java.util.List;

public class Question17_SumOf_AllEvenNumber_UsingStreamAPI_Reduce {

	public static void main(String[] args) {

		List<Integer> listOfNumber = List.of(3, 6, 8, 5, 10, 15, 2);
		int sumOfEven = listOfNumber.stream(). filter(n -> n % 2 == 0).reduce(0, (a,b) -> a+b);
		System.out.println("Sum of even number: " + sumOfEven);
	}

}
