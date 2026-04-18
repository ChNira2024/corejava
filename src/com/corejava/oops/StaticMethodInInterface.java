/*
Static methods inside interface::-
==================================
=>From 1.8version onwards we can use static methods also inside interface to define utility functions.
=>Interface static methods by-default not available to the implementation classes(override concept not applicable) so that we can’t call interface static 
method using impl class reference.
=>we should call interface static methods by using its "interface" name.
*/
package com.corejava.oops;

interface MyInterface2 
{
    // Static method in the interface
    static void staticMethod() 
	{
        System.out.println("This is a static method in the interface.");
    }
    // Abstract method
    void abstractMethod();
}
public class StaticMethodInInterface implements MyInterface2 
{
    // Implementing the abstract method
    @Override
    public void abstractMethod() 
	{
        System.out.println("Implementing the abstract method.");
    }
    public static void main(String[] args) 
	{
        // Calling the static method from the interface
        MyInterface2.staticMethod();

        // Creating an instance of MyClass and calling the abstract method
        StaticMethodInInterface obj = new StaticMethodInInterface();
        obj.abstractMethod();
		//obj.staticMethod();//CE
    }
}
//=>if we define exactly same method (as parent static method )in the implementation child class,then it’s valid but not overriding.
//=>From 1.8version onwards we can write main()method inside interface and hence we can run interface directly from the command prompt..

//public interface MyInterface 
//{
//    static void main(String[] args) 
//	{
//        System.out.println("Running main method inside an interface.");
//    }
//}

//javac MyInterface.java
//java MyInterface
//o/p: Running main method inside an interface.






