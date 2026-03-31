package com.project.rides.main;

import com.project.rides.model.*;
import com.project.rides.graph.*;
import com.project.rides.service.*;
public class MainApp {
	public static void main(String[] args) {
		Location A = new Location(0,0);
	    Location B = new Location(1,1);
	    Location C = new Location(4,1);
	    Location D = new Location(6,2);
	    
	    CityGraph cityGraph = new CityGraph();
	    
	    cityGraph.addEdge(A, B);
	    cityGraph.addEdge(A, C);
	    cityGraph.addEdge(B, D);
	    cityGraph.addEdge(C, D);
	    
	    DriverService driverService = new DriverService();
	    
	    Driver d1 = new Driver("D1", "jayant", B, true);
	    Driver d2 = new Driver("D2", "Amit", C, true);
	    Driver d3 = new Driver("D3", "rahul	", A, true);
	    
	    driverService.addDriver(d1);
	    driverService.addDriver(d2);
	    driverService.addDriver(d3);
	    

	   // driverService.showAllDrivers();
	   
	    
	    MatchingService matchingService = new MatchingService(driverService, cityGraph);
	    
	    RideService rideService = new RideService(matchingService);
	    
	    Passenger p1 = new Passenger("P1", "Rohit", B);
	    
	    Ride ride = rideService.requestRide(p1, B, D);
	    
	    if(ride != null) {
	        System.out.println("Ride booked successfully");
	    }
		
	}
	

}
