package com.corejava.streams;

import java.util.List;
import java.util.Optional;

public class Question01_Find_Max_Min_UsingStreamAPI_MAX_MIN_Method {

	public static void main(String[] args) {

		List<Integer> listOfNumber = List.of(2,8,9,1);
		System.out.println("List of number :"+listOfNumber);
		
		//To get max number
		//One way
		Optional<Integer> max = listOfNumber.stream().max(Integer ::compareTo);
		System.out.println("Max Number is: "+max.get());
		
		//2nd way
		Optional<Integer> max2 = listOfNumber.stream().max((a,b)->a.compareTo(b));
		System.out.println("Max Number is: "+max2.get());
		
		//To get min number
		//One way
		Optional<Integer> min = listOfNumber.stream().min(Integer ::compareTo);
		System.out.println("Min Number is: "+min.get());
		
		//2nd way
		Optional<Integer> min2 = listOfNumber.stream().max((a,b)->b.compareTo(a));
		System.out.println("Min Number is: "+min2.get());
	}

}
