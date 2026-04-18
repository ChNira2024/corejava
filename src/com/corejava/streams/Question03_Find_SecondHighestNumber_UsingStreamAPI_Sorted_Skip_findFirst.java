package com.corejava.streams;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Question03_Find_SecondHighestNumber_UsingStreamAPI_Sorted_Skip_findFirst {

	public static void main(String[] args) {

		List<Integer> listOfNumber = List.of(2,5,2,4,9,9,5,1);

		//1st way
		Optional<Integer> secondHighestNumber = listOfNumber.stream()
				                                .distinct().sorted(Comparator.reverseOrder())
				                                .skip(1).findFirst();


		secondHighestNumber .ifPresent(high->System.out.
		println("second highest: "+high));


		//2ndway
		Integer secondHighestNumber2 = listOfNumber.stream().distinct().sorted(Comparator .reverseOrder())
		                               .skip(1). findFirst().orElse(null);
		System.out.println("second highest: "+secondHighestNumber2);
	}

}
