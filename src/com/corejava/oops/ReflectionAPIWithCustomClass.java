package com.corejava.oops;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Constructor;
// Define your custom class
class CustomClass 
{
    private String field1;
    private int field2;

    public CustomClass() {}

    public CustomClass(String field1, int field2) 
	{
        this.field1 = field1;
        this.field2 = field2;
    }
	// Private constructor
    private CustomClass(String field1) {
        this.field1 = field1;
        System.out.println("Private Constructor called with field1: " + field1);
    }
	
	// Private method
    private void privateMethod() {
        System.out.println("Private method called!");
    }

    public String getField1() {
        return field1;
    }

    public void setField1(String field1) {
        this.field1 = field1;
    }

    public int getField2() {
        return field2;
    }

    public void setField2(int field2) {
        this.field2 = field2;
    }
}

public class ReflectionAPIWithCustomClass 
{
    public static void main(String[] args) throws Exception 
	{
        // Use CustomClass for reflection
        Class<?> clazz = CustomClass.class;

        System.out.println("Class: " + clazz.getName());
        
        // Inspect fields
        System.out.println("\nFields:");
        Field[] fields = clazz.getDeclaredFields();
        for (Field field : fields) 
		{
            System.out.println("Field Name: " + field.getName());
            System.out.println("Type: " + field.getType());
        }

        // Inspect methods
        System.out.println("\nMethods:");
        Method[] methods = clazz.getDeclaredMethods();
        for (Method method : methods) 
		{
            System.out.println("Method Name: " + method.getName());
            System.out.println("Return Type: " + method.getReturnType());
        }

        // Inspect constructors
        System.out.println("\nConstructors:");
        Constructor<?>[] constructors = clazz.getDeclaredConstructors();
        for (Constructor<?> constructor : constructors) 
		{
            System.out.println("Constructor: " + constructor);
        }
    
	
	// Access and invoke private constructor
        System.out.println("\nInvoking Private Constructor:");
        Constructor<?> privateConstructor = clazz.getDeclaredConstructor(String.class);
        privateConstructor.setAccessible(true);
        Object obj = privateConstructor.newInstance("Reflection");

        // Access and invoke private method
        System.out.println("\nInvoking Private Method:");
        Method privateMethodIs = clazz.getDeclaredMethod("privateMethod");
        privateMethodIs.setAccessible(true);
		
        privateMethodIs.invoke(obj);
    }
}

/*
=>We create an instance of the class by calling clazz.getDeclaredMethod("privateMethod") retrieves a private method named privateMethod.
=>clazz.getDeclaredMethod("privateMethod") retrieves a private method named privateMethod.
=>privateMethodIs.setAccessible(true); Since the method is private, we override its access restrictions.
=>
===output===

C:\Users\Niranjana\Desktop\CoreJava>java ReflectionAPIWithCustomClass
Class: CustomClass

Fields:
Field Name: field1
Type: class java.lang.String
Field Name: field2
Type: int

Methods:
Method Name: privateMethod
Return Type: void
Method Name: getField2
Return Type: int
Method Name: setField2
Return Type: void
Method Name: getField1
Return Type: class java.lang.String
Method Name: setField1
Return Type: void

Constructors:
Constructor: private CustomClass(java.lang.String)
Constructor: public CustomClass(java.lang.String,int)
Constructor: public CustomClass()

Invoking Private Constructor:
Private Constructor called with field1: Reflection

Invoking Private Method:
Private method called!

C:\Users\Niranjana\Desktop\CoreJava>
*/


