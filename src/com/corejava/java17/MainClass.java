package com.corejava.java17;

public class MainClass {

	public static void main(String[] args) {

		System.out.println("hi");
		//Bike Object
		Bike bike = new Bike();
		bike.bikeName();
		bike.drivingLicence("Nira162bn");
		bike.drivingRC("bbhh");
		System.out.println();
		
		Car car = new Car();
		car.carName();
		car.drivingLicence("73bb87bB");
		car.drivingRC("bsg28");
		System.out.println();
		
		Bus bus = new Bus ();
		bus.busName();
		bus.drivingLicence("jahaha88");
		bus.drivingRC("baba");
		System.out.println();
		
		Truck truck = new Truck();
		truck.truckName();
		truck.drivingLicence("nshs277");
		truck.drivingRC("hss827");
		
	}

}
