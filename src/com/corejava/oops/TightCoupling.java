/*
Coupling::-
coupling refers to the degree of dependency or interaction between different components (classes, modules, or methods) in a program.

Types of Coupling
a)Tight Coupling:
=>When classes or modules are highly dependent on each other.
=>Changes in one class often require changes in the other.
=>It makes the code less flexible and harder to maintain.

The below program are said to be tightly coupled to each other because the dependency between the components is more. 
Tightly coupling is not a good programming practice because it has several serious disadvantages.
1. Without effecting remaining components we can't modify any component hence enhancement(development) will become difficult.
2. It reduces maintainability of the application.
3. It doesn't promote reusability of the code.
It is always recommended to maintain loosely coupling between the components.

b)Loose Coupling:-
=>Loose Coupling refers to a design principle in which classes depend on abstractions (interfaces) rather than concrete implementations.
=>This improves maintainability, flexibility, and testability in an application.

*/
package com.corejava.oops;

class Engine10 {
    void start() {
        System.out.println("Engine started");
    }
}

class Car10 {
    private Engine10 engine = new Engine10();

    void startCar() {
        engine.start();
        System.out.println("Car started");
    }
}

public class TightCoupling {
    public static void main(String[] args) {
        // Create an instance of Car
        Car10 myCar = new Car10();

        // Start the car
        myCar.startCar();
    }
}

/*
In this example, the Car class is tightly coupled with the Engine class. If the Engine implementation changes, the Car class may need to change as well.

output:
C:\Users\Niranjana\Desktop\CoreJava>javac TightCoupling.java
C:\Users\Niranjana\Desktop\CoreJava>java TightCoupling
Engine started
Car started

*/