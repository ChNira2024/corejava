// Import statements must come first
package com.corejava.oops;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Constructor;

public class ReflectionAPIWithPreDefinedClass {
    public static void main(String[] args) throws Exception {
        // Example code
        Class<?> clazz = Class.forName("java.util.ArrayList");
		
		// Print the class name
        System.out.println("Class Name: " + clazz.getName());

        // Inspect fields
        Field[] fields = clazz.getDeclaredFields();
        for (Field field : fields) {
            System.out.println("Field: " + field.getName());
        }

        // Inspect methods
        Method[] methods = clazz.getDeclaredMethods();
        for (Method method : methods) {
            System.out.println("Method: " + method.getName());
        }

        // Inspect constructors
        Constructor<?>[] constructors = clazz.getDeclaredConstructors();
        for (Constructor<?> constructor : constructors) {
            System.out.println("Constructor: " + constructor.getName());
        }
    }
}

/*
****output*****

C:\Users\Niranjana\Desktop\CoreJava>java ReflectionAPIWithPreDefinedClass
Class Name: java.util.ArrayList
Field: serialVersionUID
Field: DEFAULT_CAPACITY
Field: EMPTY_ELEMENTDATA
Field: DEFAULTCAPACITY_EMPTY_ELEMENTDATA
Field: elementData
Field: size
Method: remove
Method: remove
Method: size
Method: get
Method: equals
Method: hashCode
Method: clone
Method: indexOf
Method: clear
Method: lastIndexOf
Method: isEmpty
Method: replaceAll
Method: add
Method: add
Method: add
Method: subList
Method: toArray
Method: toArray
Method: iterator
Method: contains
Method: spliterator
Method: addAll
Method: addAll
Method: set
Method: readObject
Method: writeObject
Method: forEach
Method: sort
Method: ensureCapacity
Method: trimToSize
Method: elementData
Method: grow
Method: grow
Method: indexOfRange
Method: lastIndexOfRange
Method: rangeCheckForAdd
Method: fastRemove
Method: equalsArrayList
Method: equalsRange
Method: checkForComodification
Method: hashCodeRange
Method: outOfBoundsMsg
Method: outOfBoundsMsg
Method: shiftTailOverGap
Method: batchRemove
Method: elementAt
Method: removeIf
Method: removeIf
Method: nBits
Method: setBit
Method: isClear
Method: replaceAllRange
Method: getFirst
Method: getLast
Method: addFirst
Method: addLast
Method: removeFirst
Method: removeLast
Method: removeRange
Method: removeAll
Method: retainAll
Method: listIterator
Method: listIterator
Method: checkInvariants
Constructor: java.util.ArrayList
Constructor: java.util.ArrayList
Constructor: java.util.ArrayList

C:\Users\Niranjana\Desktop\CoreJava>

*/

