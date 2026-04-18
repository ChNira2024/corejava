package com.corejava.java8;
import java.util.function.Supplier;

public class CallInstanceMethod_UsingLambdaExpressionAndMethodReference
{
	 public String instanceMethod() 
	 {
        return "Instance Method";
    }
    public static void main(String[] args) 
	{
    	CallInstanceMethod_UsingLambdaExpressionAndMethodReference obj = new CallInstanceMethod_UsingLambdaExpressionAndMethodReference();

        // Using a lambda expression
        Supplier<String> lambdaSupplier = () -> obj.instanceMethod();
		System.out.println("Lambda Result: " + lambdaSupplier.get()); // Output: Instance Method


        // Using a method reference
        Supplier<String> methodRefSupplier = obj::instanceMethod;
		System.out.println("Method Reference Result: " + methodRefSupplier.get()); // Output: Instance Method
		
    }
}

/*
The Supplier<String> functional interface has a single method get(), which returns a value.	
Explanation for Lambda Expression::-

Explanation for Method Reference::-
obj::-
obj is an instance of the class MethodReference_InstanceMethod.
It means we are referring to an instance method belonging to this object.

:: (Double Colon Operator)
This is called the method reference operator.
It is used to refer to a method without actually invoking it.

instanceMethod
This is the name of the instance method being referenced.
The method has no parameters and returns a String.

*/