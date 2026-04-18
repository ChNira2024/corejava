package com.corejava.singleton;
class Test {
    private static Test t = null;  // A static variable to hold the single instance of Test class
    private String name;           // Instance variable for name
    private int age;               // Instance variable for age

    // Private constructor to prevent instantiation from outside the class
    private Test() {}

    // Static method that provides access to the single instance of Test
    public static Test getTest() {
        if (t == null) {
            t = new Test();  // If the instance does not exist, create it
        }
        return t;  // Return the existing instance of Test
    }

    // Getters and setters for the name and age fields
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}

public class SingletonClient {
    public static void main(String[] args) {
        // Get the Singleton instance and set name and age
        Test test1 = Test.getTest();
        test1.setName("John");  // Setting name for the instance
        test1.setAge(25);       // Setting age for the instance

        // Printing name and age of the first instance
        System.out.println("Name: " + test1.getName() + ", Age: " + test1.getAge());
        System.out.println("HashCode of first instance: " + test1.hashCode());

        // Get the Singleton instance again (should be the same instance)
        Test test2 = Test.getTest();
        System.out.println("Name: " + test2.getName() + ", Age: " + test2.getAge());
        System.out.println("HashCode of second instance: " + test2.hashCode());

        // Get the Singleton instance one more time
        Test test3 = Test.getTest();
        System.out.println("Name: " + test3.getName() + ", Age: " + test3.getAge());
        System.out.println("HashCode of third instance: " + test3.hashCode());

        // Get the Singleton instance again
        Test test4 = Test.getTest();
        System.out.println("Name: " + test4.getName() + ", Age: " + test4.getAge());
        System.out.println("HashCode of fourth instance: " + test4.hashCode());
    }
}
