package com.corejava.streams;

import java.util.stream.Stream;

public class Question41_SumOf_DigitOfNumber_UsingStreamAPI {

	public static void main(String[] args) {

		int number = 12345;
		
		//1st way
		int sum = String.valueOf(number)// Convert number to String - "12345"
						. chars() // IntStream of ASCII codes for each digit
						.map(ch -> ch - '0')//Convert each character to its numeric val
						.sum(); //sum of digit
		System.out.println("Sum of digits: " + sum);
		
		//2nd way
		int sum2 = Stream.of(String.valueOf(number)
				.split("")) // Stream of ["9","8","7","6"]
				.mapToInt(Integer::parseInt) // convert each string digit to int
				.sum(); // sum all digits
		System.out.println("Sum2 of digits: " + sum2);
	}
}

