package com.corejava.sds;
import java.io.*;

class Person implements Serializable 
{
    private static final long serialVersionUID = 1L; // SerialVersionUID for compatibility

    private String name;
    private transient int age; // 'transient' field won't be serialized automatically

    public Person(String name, int age) 
	{
        this.name = name;
        this.age = age;
    }

    // Custom writeObject method
    private void writeObject(ObjectOutputStream oos) throws IOException 
	{
        oos.defaultWriteObject(); // Serialize non-transient fields(writes non-transient fields to the output stream)
        oos.writeInt(age); // Manually serialize the transient field(writes the transient field age explicitly.)
    }

    // Custom readObject method
    private void readObject(ObjectInputStream ois) throws IOException, ClassNotFoundException 
	{
        ois.defaultReadObject(); // Deserialize non-transient fields(reads non-transient fields from the input stream.)
        age = ois.readInt(); // Manually deserialize the transient field(reads the transient field age explicitly.)
    }

    @Override
    public String toString() 
	{
        return "Person{name='" + name + "', age=" + age + "}";
    }
}

public class CustomSerializationDeSerializationDemo 
{
    public static void main(String[] args) 
	{
        Person person = new Person("John Doe", 30);

        // Serialization
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("person.ser"))) 
		{
            oos.writeObject(person);
            System.out.println("Object Serialized: " + person);
        } 
		catch (IOException e) 
		{
            e.printStackTrace();
        }

        // Deserialization
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("person.ser"))) 
		{
            Person deserializedPerson = (Person) ois.readObject();
            System.out.println("Object Deserialized: " + deserializedPerson);
        } 
		catch (IOException | ClassNotFoundException e) 
		{
            e.printStackTrace();
        }
    }
}

/*
Object Serialized: Person{name='John Doe', age=30}
Object Deserialized: Person{name='John Doe', age=30}

=>The transient field age, which would normally be ignored during serialization, is explicitly written and read using custom methods.
This ensures that the age field retains its value after deserialization.
=>At the time of Person object serialization JVM will check is there any writeObject() method in Person class or not. 
If it is not available then JVM is responsible to perform serialization(default serialization). 
=>If Person class contains writeObject() method then JVM feels very happy and executes that Person class writeObject() method. The same 
rule is applicable for readObject() method also.
*/
