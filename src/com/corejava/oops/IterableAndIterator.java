package com.corejava.oops;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class IterableAndIterator {
    public static void main(String[] args) {
        List<String> items = new ArrayList<>();
        items.add("Apple");
        items.add("Banana");
        items.add("Cherry");

        // Iterable provides the Iterator
        Iterator<String> iterator = items.iterator();

        System.out.println("Using Iterator:");
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        System.out.println("\nUsing Enhanced For-Loop:");
        for (String item : items) {
            System.out.println(item);
        }
    }
}
