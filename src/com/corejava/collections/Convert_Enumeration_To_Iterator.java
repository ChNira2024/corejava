package com.corejava.collections;

import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;

public class Convert_Enumeration_To_Iterator {

    public static void main(String[] args) {

        LinkedHashSet<Object> lhs = new LinkedHashSet<>();
        lhs.add("a");
        lhs.add(5);
        lhs.add("b");
        lhs.add('c');
        lhs.add(6.7);

        System.out.println("Before removal: " + lhs);
        System.out.println();

        // Enumeration supports only read operations not remove operation...
        // Convert Enumeration to Iterator to allow removal
        Iterator<Object> itr = lhs.iterator();
        while (itr.hasNext()) {
            System.out.println(itr.next());
            itr.remove();   // ✅ supported
        }
        System.out.println("\nAfter removal: " + lhs);
    }
}
