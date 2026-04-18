package com.corejava.streams;

import java.util.Arrays;
import java.util.List;

public class Question20_Find_SUM_AVERAGE_ofAllNumber_UsingStreamAPI {

	public static void main(String[] args) {

		List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50);

		// Sum using Stream API
		int sum = numbers.stream().mapToInt(Integer::intValue).sum();// convert Integer to int

		// Average using Stream API
		double average = numbers. stream().mapToInt(Integer::intValue).average().orElse(0.0);
		System.out.println("Sum: " + sum);
		System.out.println("Average: " + average);
	}
}
