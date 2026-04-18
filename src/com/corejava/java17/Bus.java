package com.corejava.java17;

public sealed class Bus extends Vehicle_SealedClass permits Truck{
	
	public String busName() {

		System.out.println("My bus name is :Kunmun");
		return "My bus name is :Kunmun";
	}

}
