/*
=>In Java, the assert keyword is used to perform assertions, which are a mechanism for testing assumptions in your program. 
=>Assertions help developers identify and fix bugs by checking whether a condition is true at a specific point in the code.
=>Assertions are disabled by default in Java(java AssertionExample).
To enable Assertions,use the -ea or -enableassertions option when running the program: java -ea AssertionExample

*/
package com.corejava.oops;

public class AssertionExample {
    public static void main(String[] args) {
        int age = 18;

        // Simple assertion to check age
        assert age >= 18 : "Age must be at least 18";

        System.out.println("Age is valid: " + age);

        // Example of an invalid assertion
        age = 15;
        assert age >= 18 : "Age must be at least 18"; // This will throw an AssertionError

        System.out.println("This line will not execute if assertion fails.");
    }
}
/*
Execution in two way:without assertion(default) and  by enabling assertion

by default(assertion is disabled):
C:\Users\Niranjna\Desktop\CoreJava>java AssertionExample.java
Age is valid: 18
This line will not execute if assertion fails.
C:\Users\Niranjana\Desktop\CoreJava>

by enabling assertion is:
C:\Users\Niranjana\Desktop\CoreJava>java -ea AssertionExample.java
Age is valid: 18
Exception in thread "main" java.lang.AssertionError: Age must be at least 18
        at AssertionExample.main(AssertionExample.java:19)

C:\Users\Niranjana\Desktop\CoreJava>
*/