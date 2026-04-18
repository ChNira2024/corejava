package com.corejava.oops;
import java.util.*;

public class IterateOneElement_UsingIteratorRemoveMethod
{
    public static void main(String[] args) 
	{
        List<String> fruits = new ArrayList<>(Arrays.asList("Apple", "Banana", "Cherry"));

        Iterator<String> iterator = fruits.iterator();
        while (iterator.hasNext()) {
            String fruit = iterator.next();
            if (fruit.equals("Banana")) {
                iterator.remove(); // Safely removes "Banana"
            }
        }

        System.out.println(fruits); // Output: [Apple, Cherry]
    }
}
