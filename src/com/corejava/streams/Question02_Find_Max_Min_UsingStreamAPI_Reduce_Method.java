package com.corejava.streams;

import java.util.List;

public class Question02_Find_Max_Min_UsingStreamAPI_Reduce_Method {

	public static void main(String[] args) {
		
		List<Integer> listOfNumber = List.of(2,5,2,4,9,1);
		int max = listOfNumber.stream().reduce(Integer.MIN_VALUE, (a, b) -> a > b ? a : b);
		System.out.println("Maximum number: " + max);
		
		int min = listOfNumber.stream().reduce(Integer.MAX_VALUE, (a, b) -> a < b ? a : b);
		System.out.println("Minimum number: " + min);

	}

}
