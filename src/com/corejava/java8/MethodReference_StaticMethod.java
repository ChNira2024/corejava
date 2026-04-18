/*
Method Reference in java ::-
============================
=>A method reference in Java is a shorthand notation of a lambda expression that refers to an existing method by its name. 
=>Introduced in Java 8, method references make code more concise and readable when a method is already defined and matches the requirements of a 
functional interface.
=>

Syntax of Method Reference: ClassName::methodName

Types of Method References::-
==============================
i)Reference to a Static Method (syntax: ClassName::staticMethod)
ii)Reference to an Instance Method of a Particular Object (syntax: object::instanceMethod)
iii)Reference to an Instance Method of an Arbitrary Object of a Particular Type (syntax: ClassName::instanceMethod)
iv)Reference to a Constructor (syntax: ClassName::new)

note:Method references make the code more concise and readable, especially when the lambda expression is just calling a method.

*/
/*
import java.util.function.Function;
public class MethodReference_StaticMethod 
{
    public static void main(String[] args) 
	{
        // Using a lambda expression
        Function<String, Integer> lambdaFunction = str -> Integer.parseInt(str); //pre-defined

        // Using a method reference
        Function<String, Integer> methodRefFunction = Integer::parseInt;

        System.out.println(lambdaFunction.apply("123")); // Output: 123
        System.out.println(methodRefFunction.apply("456")); // Output: 456
    }
}
*/
package com.corejava.java8;

import java.util.function.Function;
class MathUtil 
{
    // Static method
    public static int square(int number) 
	{
        return number * number;
    }
}
public class MethodReference_StaticMethod 
{
    public static void main(String[] args) 
	{
        // Using a lambda expression
        Function<Integer, Integer> lambda = num -> MathUtil.square(num);
        System.out.println("Lambda Result: " + lambda.apply(5)); // Output: 25

        // Using a method reference
        Function<Integer, Integer> methodRef = MathUtil::square;
        System.out.println("Method Reference Result: " + methodRef.apply(5)); // Output: 25
    }
}


/*
Method Reference::-
----------------------
=>Method references are a way to refer to a method (static, instance, or constructor) by its name. 
They don't execute the method; instead, they act as a handle that can be used later to call the method.  
They are a key feature in making code more readable and less verbose, especially when working with functional interfaces.

Q)Can i use return type Supplier<>?
Ans: No, you should NOT use Supplier<T> for the lambda expression.Because Supplier<T> Does Not Take Arguments.
=>A Supplier<T> is used only when there are no input arguments.

Explanation:
Static Method Reference: Integer::parseInt refers to the static method parseInt of the Integer class.

o/p:


*/