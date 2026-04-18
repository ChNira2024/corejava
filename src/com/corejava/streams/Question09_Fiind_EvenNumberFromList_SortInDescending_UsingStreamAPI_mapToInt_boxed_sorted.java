package com.corejava.streams;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

class Question09_Fiind_EvenNumberFromList_SortInDescending_UsingStreamAPI_mapToInt_boxed_sorted 
{
	public static void main(String[] args) 
	{
		List<Integer> listOfNumber = List.of(2,5,2,4,8,9,9,5,1);
		
		//Integer value-1st way
		List<Integer> evenNumberThenDesc = listOfNumber.stream()
											.mapToInt(Integer::intValue) //convert Integer -> int
											.filter(n -> n % 2 == 0)
		
											//only even numbers
											.boxed() // convert int -> Integer
											.sorted(Comparator.reverseOrder()) // sort descending
											.collect(Collectors.toList());
		System.out.println("EvenNumber then Desc order: "+evenNumberThenDesc);
	}
}	