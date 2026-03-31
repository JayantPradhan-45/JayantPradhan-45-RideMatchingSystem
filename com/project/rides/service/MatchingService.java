package com.project.rides.service;

import com.project.rides.graph.CityGraph;
import com.project.rides.model.*;
import com.project.rides.util.IdGenerator;


public class MatchingService {
	private DriverService diverService;
	private CityGraph cityGraph;
	private Driver driver;
	
	public MatchingService(DriverService diverService, CityGraph cityGraph) {
		 this.diverService = diverService;
	     this.cityGraph = cityGraph;
		
	}
	public Driver findNearestDriver(Location passengerLocation) {
	    Driver nearestDriver = null;
	    int minDistance = Integer.MAX_VALUE;
	    
	  
	    for (Driver driver : diverService.getAvailableDrivers()) {
	        int distance = cityGraph.dijkstra(driver.getLocation()).get(passengerLocation);
	        System.out.println("Driver name -> " + driver.getName() + " (Distance " + distance + " km from you)");
	      
	        if (distance < minDistance) {
	            minDistance = distance;
	            nearestDriver = driver;
	        }
	    }
	    System.out.println("-----------------------------------");

	    return nearestDriver;
	}
	public Ride assignRide(Passenger passenger, Location pickup, Location drop) {
	    Driver nearestDriver = findNearestDriver(pickup);
	    if (nearestDriver == null) {
	        System.out.println("No driver available right now.");
	        return null;
	    }

	    // Driver ko busy mark kar do
	    nearestDriver.setAvailable(false);

	    // Ride ID generate karo
	    String rideId = IdGenerator.generateRideId();

	    // Ride object create karo
	    Ride ride = new Ride(rideId, passenger,driver, pickup, drop, false);

	    System.out.println("Ride assigned to driver: " + nearestDriver.getName());
	    return ride;
	}

}
