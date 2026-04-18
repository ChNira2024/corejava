package com.corejava.collections;
import java.util.*;
class Program3
{
	public static void main(String[] args) 
	{
		//create a list
		List<Integer> l1 = new ArrayList<Integer>();
		System.out.println(l1);

		//boolean add(Object o);....add an element at the end of list
		l1.add(34);
		l1.add(45);
		l1.add(56);
		l1.add(36);
		l1.add(78);
		l1.add(27);
		l1.add(67);
		System.out.println(l1);

		
	}
}
