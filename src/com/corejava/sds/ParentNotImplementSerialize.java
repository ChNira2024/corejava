package com.corejava.sds;
import java.io.*;

// Parent class NOT implementing Serializable
class Person4 {
    private String name;
    private int age;

    public Person4(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + "}";
    }
}

// Child class implementing Serializable
class Employee4 extends Person4 implements Serializable {
    private static final long serialVersionUID = 1L;

    private String department;

    public Employee4(String name, int age, String department) {
        super(name, age);
        this.department = department;
    }

    // Custom Serialization
    private void writeObject(ObjectOutputStream oos) throws IOException {
        oos.defaultWriteObject(); // Serialize child fields
        oos.writeUTF(getName());  // Serialize parent's 'name'
        oos.writeInt(getAge());   // Serialize parent's 'age'
    }

    // Custom Deserialization
    private void readObject(ObjectInputStream ois) throws IOException, ClassNotFoundException {
        ois.defaultReadObject(); // Deserialize child fields
        String name = ois.readUTF(); // Deserialize parent's 'name'
        int age = ois.readInt();     // Deserialize parent's 'age'

        // Initialize parent fields
        new Person(name, age);
    }

    @Override
    public String toString() {
        return super.toString() + ", Employee{department='" + department + "'}";
    }
}

public class ParentNotImplementSerialize {
    public static void main(String[] args) {
        Employee employee = new Employee("John Doe", 30, "Engineering");

        // Serialization
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("employee.ser"))) {
            oos.writeObject(employee);
            System.out.println("Serialized Object: " + employee);
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Deserialization
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("employee.ser"))) {
            Employee deserializedEmployee = (Employee) ois.readObject();
            System.out.println("Deserialized Object: " + deserializedEmployee);
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
/*
Serialized Object: Person{name='John Doe', age=30}, Employee{department='Engineering'}
Deserialized Object: Person{name='John Doe', age=30}, Employee{department='Engineering'}
*/