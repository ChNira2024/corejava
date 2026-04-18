package com.corejava.java8;
interface Greeting 
{
    void sayHello();
}

public class AnonymousInnerClassWithInterface 
{
    public static void main(String[] args) 
	{
        // Anonymous inner class implementing Greeting
        Greeting greeting = new Greeting() {
            @Override
            public void sayHello() {
                System.out.println("Hello, World!");
            }
        };

        greeting.sayHello(); // Output: Hello, World!
    }
}
