package com.corejava.sds;
import java.io.*;

class Person7 implements Serializable {
    private static final long serialVersionUID = 1L; // Explicitly defined serialVersionUID
    private String name;
    private int age;

    public Person7(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + "}";
    }
}

public class WithSerialVersionUID {
    public static void main(String[] args) {
        // Serialization
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("person.ser"))) {
            oos.writeObject(new Person7("John", 30));
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Deserialization
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("person.ser"))) {
            Person7 person = (Person7) ois.readObject();
            System.out.println("Deserialized: " + person);
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
/*
Why serialVersionUID Matters?
The serialVersionUID ensures version compatibility during serialization/deserialization.
If you change the Person class (e.g., add a new field) but keep the same serialVersionUID, deserialization will work without an InvalidClassException.

output::-
Deserialized: Person{name='John', age=30}


*/