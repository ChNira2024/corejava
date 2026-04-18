package com.corejava.oops;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

class Person 
{
    private String name = "John Doe"; // Private field

    private String greet() 
	{          // Private method
        return "Hello, " + name;
    }
}

public class AccessPrivateFieldMethod_UsingReflectionAPI 
{
    public static void main(String[] args) 
	{
        try {
            // Create an instance of the target class
            Person person = new Person();

            // Get the Class object for the Person class
            Class<?> personClass = person.getClass();

            // Access the private field "name"
            Field nameField = personClass.getDeclaredField("name");
            nameField.setAccessible(true); // Make it accessible

            // Get the value of the private field
            String nameValue = (String) nameField.get(person);
            System.out.println("Private field value: " + nameValue);

            // Modify the private field value
            nameField.set(person, "Jane Smith");
            System.out.println("Modified field value: " + nameField.get(person));

            // Access the private method "greet"
            Method greetMethod = personClass.getDeclaredMethod("greet");
            greetMethod.setAccessible(true); // Make it accessible

            // Invoke the private method
            String greetResult = (String) greetMethod.invoke(person);
            System.out.println("Private method result: " + greetResult);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
/*
Private field value: John Doe
Modified field value: Jane Smith
Private method result: Hello, Jane Smith
*/