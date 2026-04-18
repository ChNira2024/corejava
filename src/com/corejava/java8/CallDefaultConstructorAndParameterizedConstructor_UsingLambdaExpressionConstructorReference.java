package com.corejava.java8;
import java.util.function.Supplier;
import java.util.function.BiFunction;

class Student2 
{
    private String name;
    private int age;

    // Default constructor
    public Student2() 
	{
        this.name = "Unknown";
        this.age = 0;
    }

    // Parameterized constructor
    public Student2(String name, int age) 
	{
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() 
	{
        return "Student{name='" + name + "', age=" + age + "}";
    }
}

public class CallDefaultConstructorAndParameterizedConstructor_UsingLambdaExpressionConstructorReference
{
    public static void main(String[] args) 
	{
        // Reference to the default constructor
        Supplier<Student2> defaultConstructorLambda = () -> new Student2(); //it create object of Student class but we can not store it in Student directly because it is Lambda function.So we need to store it in one functional interface i.e Supplier
        System.out.println("Default Constructor (Lambda): " + defaultConstructorLambda.get());

        Supplier<Student2> defaultConstructorMethodRef = Student2::new;
        System.out.println("Default Constructor (Method Reference): " + defaultConstructorMethodRef.get());

        // Reference to the parameterized constructor(Lambda with Parameterized constructor)
        BiFunction<String, Integer, Student> paramConstructorLambda = (name, age) -> new Student(name, age);
        System.out.println("Parameterized Constructor (Lambda): " + paramConstructorLambda.apply("Alice", 20));

        BiFunction<String, Integer, Student> paramConstructorMethodRef = Student::new;
        System.out.println("Parameterized Constructor (Method Reference): " + paramConstructorMethodRef.apply("Alice", 20));
    }
}


/*
Explanation for Lambda Expression::-
Supplier<T> is a functional interface with the method T get(), which returns an instance of T.
The lambda () -> new Student() creates a new Student object using the default constructor.When calling defaultConstructorLambda.get(), it returns Student{name='Unknown', age=0}
=>Supplier<Student> defaultConstructorLambda = () -> new Student(); //it create object of Student class but we can store it in Student class directly because 
it is Lambda function.So we need to store it in one functional interface having class Student i.e Supplier<Student>

Explanation For Constructor Reference ::-
Student::new is a constructor reference to the default constructor.
Equivalent to () -> new Student(), but more concise.Calling defaultConstructorMethodRef.get() also creates: Student{name='Unknown', age=0}



note:Method references make the code more concise and readable, especially when the lambda expression is just calling a method.

o/p:
Default Constructor (Lambda): Student{name='Unknown', age=0}
Default Constructor (Method Reference): Student{name='Unknown', age=0}
Parameterized Constructor (Lambda): Student{name='Alice', age=20}
Parameterized Constructor (Method Reference): Student{name='Alice', age=20}

*/