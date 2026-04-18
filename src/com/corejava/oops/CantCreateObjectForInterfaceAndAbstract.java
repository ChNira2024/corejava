/*
Q)Why we couldn't create object for interface and abstract class ?
Interfaces ::-
Purpose: In Java, we cannot instantiate (create objects of) interfaces and abstract classes directly 
because they are incomplete—they contain abstract methods (methods without implementation).

Reason: An interface only contains method declarations (abstract methods, until Java 8). It does not provide method implementations (except default and static 
		methods in Java 8+).Since the behavior of the methods is undefined, creating an object of an interface would be meaningless,creating an object would 
		result in incomplete functionality.

Abstract Classes
Purpose: Abstract classes can have both abstract methods (without implementation) and concrete methods (with implementation). 
		 They are meant to be extended by other classes.

Reason: Abstract classes are incomplete by design. They may have abstract methods that do not have any implementation. 
		An abstract class may have one or more abstract methods (methods without a body) that do not have a concrete implementation. 
		Creating an object of an abstract class would be problematic because there would be no way to execute the abstract methods.
*/		
// Interface example
package com.corejava.oops;

interface MyInterface {
    void myMethod();
}

// Abstract class example
abstract class MyAbstractClass {
    abstract void myAbstractMethod();
    void myConcreteMethod() {
        System.out.println("This is a concrete method.");
    }
}

// Concrete class implementing the interface and extending the abstract class
class MyClass extends MyAbstractClass implements MyInterface {
    @Override
    public void myMethod() {
        System.out.println("Implementing myMethod from MyInterface.");
    }

    @Override
    void myAbstractMethod() {
        System.out.println("Implementing myAbstractMethod from MyAbstractClass.");
    }
}

public class CantCreateObjectForInterfaceAndAbstract {
    public static void main(String[] args) {
        MyClass obj = new MyClass();
        obj.myMethod();
        obj.myAbstractMethod();
        obj.myConcreteMethod();
    }
}
/*
Explanation:
-MyInterface defines a method myMethod() without implementation.

-MyAbstractClass defines an abstract method myAbstractMethod() and a concrete method myConcreteMethod().

-MyClass provides implementations for the abstract methods from both the interface and the abstract class.

-By creating an object of MyClass, you can call the implemented methods. However, you cannot create objects of MyInterface or MyAbstractClass directly because 
they are not complete on their own.

*/