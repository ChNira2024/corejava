/*
Iterator in Java::-
===================
=>An Iterator in Java is an interface used to traverse (iterate) over collections like ArrayList, HashSet, LinkedList, etc. 
=>It allows accessing elements one by one without exposing the internal structure of the collection.

Key Features of Iterator
✅ Supports forward-only traversal of a collection.
✅ Provides methods to check and retrieve elements.
✅ Can be used to remove elements safely while iterating.

Methods in Iterator Interface::-
------------------------------
The Iterator interface provides three main methods:
i)boolean hasNext()	Returns true if there are more elements to iterate.
ii)E next()	Returns the next element in the iteration.
iii)void remove()	Removes the last element returned by next() (optional operation).

Removing Elements Using Iterator.remove()
⚠️ Removing elements directly in a loop using for-each may cause ConcurrentModificationException.
✅ Use Iterator.remove() to avoid this issue.

Difference Between Iterator and for-each Loop::-
--------------------------------------------------
Feature	         Iterator	                     for-each Loop
Traversal	     Only forward	                 Only forward
Modification	remove() allows safe removal	Removing elements may cause ConcurrentModificationException
Flexibility	    Works with all Collections	    Works with Iterable Collections
*/
package com.corejava.oops;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class IterateAllElements_UsingIterator
{
    public static void main(String[] args) 
	{
        List<String> names = new ArrayList<>();
        names.add("Alice");
        names.add("Bob");
        names.add("Charlie");

        // Obtain an iterator
        Iterator<String> iterator = names.iterator();

        // Iterate through the list
        while (iterator.hasNext()) {
            String name = iterator.next();
            System.out.println(name);
        }
    }
}
/*
Alice
Bob
Charlie


*/