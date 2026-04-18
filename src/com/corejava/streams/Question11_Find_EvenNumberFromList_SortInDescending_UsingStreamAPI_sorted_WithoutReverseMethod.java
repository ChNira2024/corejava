package com.corejava.streams;

import java.util.List;
import java.util.stream.Collectors;

class Question11_Find_EvenNumberFromList_SortInDescending_UsingStreamAPI_sorted_WithoutReverseMethod 
{
	public static void main(String[] args) 
	{
		List<Integer> listOfNumber = List.of(2,5,2,4,8,9,9,5,1);
		
		//Integer value-1st way
		List<Integer> evenNumberThenDesc = listOfNumber.stream()
											.filter(n -> n % 2 == 0)
											.sorted((a,b)->b-a) // sort descending //a-b is ascending
											.collect(Collectors.toList());
		System.out.println("EvenNumber then Desc order: "+evenNumberThenDesc);
	}
}	