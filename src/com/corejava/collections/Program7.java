package com.corejava.collections;
import java.util.*;
class Program7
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

		//create a second list
		List<Integer> l2 = new ArrayList<Integer>();
		System.out.println(l2);
		//boolean addAll(Collection c);....add all element at the end of list
		l2.addAll(l1);
		System.out.println(l2);

		//boolean add(int index.element);....add an element in the given indexes
		l2.add(2,46);
		System.out.println(l2);

		//create a second list
		List<Integer> l3 = new ArrayList<Integer>();
		System.out.println(l3);
		//boolean addAll(Collection c);....add all element at the end of list
		l3.addAll(l2);
		System.out.println(l2);
		//boolean addAll(int index,Collection c);....add all element in the given indexes
		l3.addAll(5,l2);
		System.out.println(l3);

		//remove(int index)------>remove a perticular object by given indexes
		l3.remove(5);
		System.out.println(l3);
		System.out.println("jk");
		//removeAll(Collection c)------>remove all elements by given indexes
		l3.removeAll(l3);
		System.out.println(l3);


		List<Integer> l4 = new ArrayList<Integer>();
		l1.retainAll(l3);
		System.out.println(l1);

		l3.clear();
		System.out.println(l1);
		l3.contains(5);
		System.out.println(l3);
	System.out.println("jk");
		l1.containsAll(l1);
		System.out.println(l1);
		l1.add(5);
		l1.add(9);
		//l1.add("ssu");
		System.out.println(l1);
		l1.containsAll(l1);
		System.out.println(l1);
		l1.size();
		System.out.println(l1);
		//l1.Iterator iterator();
		//System.out.println(l1);

		

	}
}
