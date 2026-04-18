/*
Anonymous Inner Class in Java.An anonymous inner class is a class without a name that is used to implement an interface or extend a class on the fly.

Key Characteristics ::-
=>No Class Name: It is defined within a single expression.
=>Inline Implementation: Used when a class is needed only once.
=>Can Extend a Class or Implement an Interface:
->Extending a class.
->Implementing one or more methods of an interface.

note: Anonymous inner class can extend concrete class, can extend abstract class,can implement interface with any number of methods 
*/
package com.corejava.java8;

abstract class Animal 
{
    abstract void makeSound();
}

public class AnonymousInnerClassWithExtendClass 
{
    public static void main(String[] args) 
	{
        // Anonymous inner class extending Animal
        Animal animal = new Animal() {
            @Override
            void makeSound() {
                System.out.println("Roar!");
            }
        };

        animal.makeSound(); // Output: Roar!
    }
}

/*
// Abstract class
abstract class Animal 
{
    abstract void makeSound();
}

// Concrete subclass extending Animal
class Lion extends Animal 
{
    @Override
    void makeSound() 
	{
        System.out.println("Roar!");
    }
}

public class Main 
{
    public static void main(String[] args)
	{
        // Instantiate the concrete subclass
        Animal animal = new Lion();

        // Call the method
        animal.makeSound(); // Output: Roar!
    }
}

*/