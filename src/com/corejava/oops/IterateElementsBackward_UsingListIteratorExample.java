/*
Enhanced Iterators: ListIterator::-
=================================
=>Iterator only moves forward, but ListIterator can move both forward and backward.
=>Available only for List implementations (ArrayList, LinkedList).

*/
package com.corejava.oops;

import java.util.*;

public class IterateElementsBackward_UsingListIteratorExample 
{
    public static void main(String[] args) 
	{
        List<String> list = new ArrayList<>(Arrays.asList("A", "B", "C"));

        ListIterator<String> listIterator = list.listIterator(list.size()); // Start at the end

        while (listIterator.hasPrevious()) {
            System.out.println(listIterator.previous());
        }
    }
}
/*
output::-
---------
C
B
A

*/