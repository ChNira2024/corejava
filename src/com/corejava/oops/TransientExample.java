/*
Transient ::-
============
1.Transient is the modifier applicable only for variables but not for methods and classes.
2. At the time of serialization if we don't want to serialize the value of a particular variable to meet the security constraints then we should declare 
that variable with transient modifier.
3. At the time of serialization jvm ignores the original value of the transient variable and save default value that is transient means "not to serialize".
4. Static variables are not part of object state hence serialization concept is not applicable for static variables duo to this declaring a static variable 
as transient there is no use.
5. Final variables will be participated into serialization directly by their values due to this declaring a final variable as transient there is no impact.

=>The transient keyword in Java is used to indicate that a particular instance variable of a class should not be serialized.
=>If an object is not-serialized(Deserialized), the transient variables will be assigned their default values (e.g., null for objects, 0 for numbers, false for booleans) 
because they are not serialized.
=>Serialization is the process of converting an object's state into a byte stream, which can then be saved to a file or transmitted over a network.

note: static variables are not part of an instance, they are never serialized anyway. 
note: Serialization only happens for instance fields (non-static fields).
note: Final variables will be participated into serialization directly by their values due to this declaring a final variable as transient there is no impact.

means:
if serialize --> same value from user input
if deserialized -->default value from JVM(null,numbers,object etc)
*/
package com.corejava.oops;

import java.io.*;
class Employee2 implements Serializable 
{
    private String name;
    private transient String password;  // Marked as transient
    private int age;

    // Constructor
    public Employee2(String name, String password, int age) 
	{
        this.name = name;
        this.password = password;
        this.age = age;
    }

    // Getter methods
    public String getName() { return name; }
    public String getPassword() { return password; }
    public int getAge() { return age; }

    // toString method to display object data
    @Override
    public String toString() 
	{
        return "Employee2{name='" + name + "', password='" + password + "', age=" + age + '}';
    }
}

public class TransientExample 
{
    public static void main(String[] args) 
	{
        // Create an Employee object
        Employee2 emp = new Employee2("John Doe", "secretPassword123", 30);

        // Serialize the object to a file
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("employee.ser"))) 
		{
            out.writeObject(emp);
            System.out.println("Object Serialized: " + emp);
        } 
		catch (IOException e) 
		{
            e.printStackTrace();
        }

        // Deserialize the object from the file
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("employee.ser"))) 
		{
            Employee deserializedEmp = (Employee) in.readObject();
            System.out.println("Object Deserialized: " + deserializedEmp);
        } 
		catch (IOException | ClassNotFoundException e) 
		{
            e.printStackTrace();
        }
    }
}

/*
Object Serialized: Employee{name='John Doe', password='secretPassword123', age=30}
Object Deserialized: Employee{name='John Doe', password='null', age=30}

*/

/*
Volatile in java ::-
===================
1.Volatile is the modifier applicable only for variables but not for classes and 
methods.
2. If the value of variable keeps on changing such type of variables we have to 
declare with volatile modifier.

*/