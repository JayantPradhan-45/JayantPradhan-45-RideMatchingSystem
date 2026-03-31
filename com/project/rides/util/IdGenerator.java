package com.project.rides.util;

public class IdGenerator {
	private static int driverCounter = 100;
	private static int passengerCounter =100;
	private static int ridecounter=100;
	public static String generateDriverId() {
		String id = "D"+driverCounter;
		driverCounter++;
		return id;
	}
	public static String generatePassengerId() {
		String id = "P"+passengerCounter;
		passengerCounter++;
		return id;
	}
	public static String generateRideId() {
		String id = "R"+ridecounter;
		ridecounter++;
		return id;
	}

}
