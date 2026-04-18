package com.corejava.streams;

import java.util.List;

public class Question14_CheckAllElement_NegativeOrNot_UsingStreamAPI_anyMatch {

	public static void main(String[] args) {

		List<Integer> listOfNumber = List.of(2,5,2,4, 8,9,9,5,1);
		
		//Integer value-1st way
		boolean hasNegative = listOfNumber.stream().anyMatch(n -> n < 0);

			if (hasNegative) {
				System.out.println("list contains at least one negative number");
			} 
			else {
				System.out.println("Is Negative Number: "+hasNegative);

			}
	}
}
