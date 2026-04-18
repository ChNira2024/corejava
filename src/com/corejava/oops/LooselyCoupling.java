// Step 1: Create an Interface
package com.corejava.oops;

interface Engine2 
{
    void start();
}

// Step 2: Implement the Interface (Multiple Implementations Possible)
class PetrolEngine2 implements Engine2
{
    public void start() {
        System.out.println("Petrol Engine Starting...");
    }
}

class DieselEngine implements Engine2 
{
    public void start() {
        System.out.println("Diesel Engine Starting...");
    }
}

// Step 3: Car Class depends on Interface, not Concrete Implementation
class Car2 
{
    private Engine2 engine; // ✅ No direct dependency on PetrolEngine or DieselEngine

    // Constructor Injection (Dependency Injection)
    public Car2(Engine2 engine) {
        this.engine = engine;
    }

    void startCar() {
        engine.start();
        System.out.println("Car is running...");
    }
}

// Step 4: Main Method - Choose Engine Dynamically
public class LooselyCoupling 
{
    public static void main(String[] args) 
	{
        Engine2 petrol = new PetrolEngine2(); // Choose Petrol Engine
        Car2 car1 = new Car2(petrol);
        car1.startCar();

        Engine2 diesel = new DieselEngine(); // Switch to Diesel Engine
        Car2 car2 = new Car2(diesel);
        car2.startCar();
    }
}

/*
Benefits of Loose Coupling:
✔ Easier to maintain – We can change PetrolEngine to DieselEngine without modifying Car.
✔ Extensible – We can add an ElectricEngine without modifying the existing Car class.
✔ Testable – We can mock Engine for unit testing without modifying Car.


*/