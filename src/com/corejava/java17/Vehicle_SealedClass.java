package com.corejava.java17;

public  sealed class Vehicle_SealedClass permits Bike,Car,Bus{

	private String dl;
	private String rc;
	
	public String drivingLicence(String dl) {
		System.out.println("My DL is : "+dl);
		
		return "Every Vehicle must have "+ dl;
	}
	
	public String drivingRC(String rc) {
		System.out.println("My RC is  :"+rc);
		
		return "Every Veicle must have "+rc;
	}
}
