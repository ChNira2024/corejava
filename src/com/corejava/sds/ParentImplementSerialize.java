package com.corejava.sds;
import java.io.*;

// Parent class implementing Serializable
class Person3 implements Serializable {
    private static final long serialVersionUID = 1L; // SerialVersionUID for compatibility

    private String name;
    private int age;

    public Person3(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + "}";
    }
}

// Child class also Serializable by inheritance
class Employee extends Person {
    private static final long serialVersionUID = 1L;

    private String department;

    public Employee(String name, int age, String department) {
        super(name, age);
        this.department = department;
    }

    @Override
    public String toString() {
        return super.toString() + ", Employee{department='" + department + "'}";
    }
}

public class ParentImplementSerialize {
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