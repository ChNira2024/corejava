package com.corejava.sds;
import java.io.*;

// Serializable class
class Person5 implements Serializable {
    private static final long serialVersionUID = 1L; // SerialVersionUID for compatibility

    private String name;
    private transient int age; // 'transient' field won't be serialized

    public Person5(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + "}";
    }
}

public class SerializationDeSerializationDemo {
    public static void main(String[] args) {
        Person5 person = new Person5("John Doe", 30);

        // Serialization
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("person.ser"))) {
            oos.writeObject(person); //the value of the transient field is ignored by the ObjectOutputStream.
            System.out.println("Object Serialized: " + person);
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Deserialization
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("person.ser"))) {
            Person5 deserializedPerson = (Person5) ois.readObject();
            System.out.println("Object Deserialized: " + deserializedPerson);
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
/*
Object Serialized: Person{name='John Doe', age=30}
Object Deserialized: Person{name='John Doe', age=0}

Explanation:-
=>When a field is declared as transient, it is not written to the serialized stream. This means that during serialization, the value of the transient 
field is ignored by the ObjectOutputStream.
=>The value is still present in the object in memory during the serialization process. If you print the object (e.g., via toString()), 
you will see the original value.
=>when you print the object before or after calling writeObject(), you will see the value of all fields, including the transient field.
=>The transient field is not serialized into the byte stream, but its value remains unchanged in the program until the object is deserialized.
=>During deserialization, the JVM creates a new instance of the class.
=>For transient fields, since their values were not written to the stream, they are re-initialized to their default values.

toString():-
The toString() method in Java is a built-in method that provides a string representation of an object. 
It's defined in the Object class, which is the superclass of all Java classes.
Example:System.out.println(person); // Calls person.toString()
*/
