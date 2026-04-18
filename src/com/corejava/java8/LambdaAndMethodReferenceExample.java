package com.corejava.java8;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;


public class LambdaAndMethodReferenceExample 
{
    public static void main(String[] args) 
	{
        // Using a lambda expression
        BiFunction<String, Integer, Student> lambda = (name, age) -> new Student(name, age);
        Student studentFromLambda = lambda.apply("Alice", 20);
        System.out.println("Result from Lambda: " + studentFromLambda);

        // Using a method reference
        BiFunction<String, Integer, Student> methodRef = Student::new;
        Student studentFromMethodRef = methodRef.apply("Bob", 22);
        System.out.println("Result from Method Reference: " + studentFromMethodRef);

        // Storing both results in a list for further use
        List<Student> students = new ArrayList<>();
        students.add(studentFromLambda);
        students.add(studentFromMethodRef);

        System.out.println("All Students:");
        students.forEach(System.out::println);
    }
}
