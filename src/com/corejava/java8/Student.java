package com.corejava.java8;

class Student 
{
    private String name;
    private int age;

    // Constructor
    public Student(String name, int age) 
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
