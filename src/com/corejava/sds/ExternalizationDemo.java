package com.corejava.sds;
import java.io.*;

class Person2 implements Externalizable {
    private String name;
    private int age;

    // Default constructor is mandatory for Externalizable
    public Person2() {
        System.out.println("Default constructor called");
    }

    public Person2(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public void writeExternal(ObjectOutput out) throws IOException {
        System.out.println("Custom writeExternal() called");
        out.writeObject(name); // Serialize 'name'
        out.writeInt(age);     // Serialize 'age'
    }

    @Override
    public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
        System.out.println("Custom readExternal() called");
        name = (String) in.readObject(); // Deserialize 'name'
        age = in.readInt();              // Deserialize 'age'
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + "}";
    }
}

public class ExternalizationDemo {
    public static void main(String[] args) {
        Person person = new Person("John Doe", 30);

        // Serialization
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("person.ext"))) {
            oos.writeObject(person);
            System.out.println("Serialized Object: " + person);
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Deserialization
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("person.ext"))) {
            Person deserializedPerson = (Person) ois.readObject();
            System.out.println("Deserialized Object: " + deserializedPerson);
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
/*
Custom writeExternal() called
Serialized Object: Person{name='John Doe', age=30}
Default constructor called
Custom readExternal() called
Deserialized Object: Person{name='John Doe', age=30}

Default Constructor: The default constructor is required because the JVM creates the object during deserialization before calling .readExternal()
Control: Only explicitly mentioned fields ( and in this case) are serialized and deserialized.nameage
*/