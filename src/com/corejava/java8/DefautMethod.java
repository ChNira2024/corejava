/*
Default methods inside interface::-
===================
=>Until 1.7 version onwards inside interface we can take only public abstract methods.
=>public static final variables(every method present inside interface is always public and abstract whether we are declaring or not).
=>Every variable declared inside interface is always public static final whether we are declaring or not.
=>But from 1.8 version onwards in addition to these, we can declare default concrete methods also inside interface,which are also known as defender methods.
=>We can declare default method with the keyword “default” as follows..
default void m1()
{ 
 System.out.println (“Default Method”); 
}

=>Default methods also known as defender methods or virtual extension methods.
=>The main advantage of default methods is without effecting implementation classes we can add new functionality to the interface(backward compatibility).
=>We can’t override object class methods as default methods inside interface otherwise we get compiletime error.

interface Interf 
{ 
 default inthashCode() 
 { 
	return 10; 
 } 
}
=>Reason: object class methods are by-default available to every java class hence it’s not required to bring through default methods.

=>if Two interfaces contain default method with same signature then there may be a chance of ambiguity problem(diamond problem) to the implementation class.
To overcome this problem we should override default method in the implementation class and providing own implementation logic otherwise we get compiletime error.

Example:-
interface InterfaceA {
    default void display() {
        System.out.println("InterfaceA display method");
    }
}

interface InterfaceB {
    default void display() {
        System.out.println("InterfaceB display method");
    }
}

public class MyClass implements InterfaceA, InterfaceB {
    // Overriding the conflicting default method
    @Override
    public void display() {
        System.out.println("MyClass display method");
    }

    public static void main(String[] args) {
        MyClass obj = new MyClass();
        obj.display(); // Calls the overridden method in MyClass
    }
}
Explnation::-
Both InterfaceA and InterfaceB have a default method named display().

MyClass implements both interfaces, which would cause a compile-time error due to the ambiguity.

To resolve this, MyClass overrides the display() method, providing its own implementation.

*/

