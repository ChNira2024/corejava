package com.corejava.sds;
import java.io.*;

class Person6 implements Serializable {
    private String name;
    private int age;

    public Person6(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + "}";
    }
}

public class WithoutSerialVersionUID {
    public static void main(String[] args) {
        // Serialization
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("person.ser"))) {
            oos.writeObject(new Person6("John", 30));
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Deserialization
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("person.ser"))) {
            Person6 person = (Person6) ois.readObject();
            System.out.println("Deserialized: " + person);
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
/*
If serialVersionUID Was Not Defined?
Java would generate a default one based on class structure.
Any modification in the class (e.g., adding a new field) could change the default serialVersionUID, causing deserialization to fail.

output::-
Deserialized: Person{name='John', age=30}
*/