/*
Loose Coupling:
=>When classes or modules interact with minimal dependencies.(Changing one class does not require modifying dependent classes.)
=>Loose Coupling Achieved through abstractions (e.g., interfaces, dependency injection).
=>This makes the system more flexible, maintainable, flexibility, maintainability, and reusability..

Why is Loose Coupling Important?
✅ Easier Maintenance → Changing one class does not require modifying dependent classes.
✅ Better Testability → Easier to mock dependencies during unit testing.
✅ Improved Scalability → New implementations can be added without affecting existing code.
✅ Reusability → Components can be reused in different parts of the application.


*/
package com.corejava.oops;

interface Engine {
    void start();
}

class PetrolEngine implements Engine {
    public void start() {
        System.out.println("Petrol engine started");
    }
}

class Car {
    private Engine engine;

    Car(Engine engine) {
        this.engine = engine;
    }

    void startCar() {
        engine.start();
        System.out.println("Car started");
    }
}

public class LooseCoupling {
    public static void main(String[] args) {
        Engine petrolEngine = new PetrolEngine();
        Car car = new Car(petrolEngine);
        car.startCar();
    }
}

/*
In this example, the Car class depends on the Engine interface, not a specific implementation. 
This reduces coupling and makes it easy to swap out Engine implementations.


*/