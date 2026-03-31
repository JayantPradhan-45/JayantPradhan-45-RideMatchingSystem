package com.project.rides.service;

import java.util.*;


import com.project.rides.model.*;

public class RideService {
	 private MatchingService matchingService;
	    private List<Ride> rides;

	    public RideService(MatchingService matchingService) {
	        this.matchingService = matchingService;
	        this.rides = new ArrayList<>();
	    }

	   
	    public Ride requestRide(Passenger passenger, Location pickup, Location drop) {
	        Ride ride = matchingService.assignRide(passenger, pickup, drop);
	        if (ride != null) {
	            rides.add(ride); 
	            System.out.println("Ride started with ID: " + ride.getId());
	        }
	        return ride;
	    }

	   
	    public void completeRide(Ride ride) {
	        ride.setCompleted(true);
	        ride.getDriver().setAvailable(true); 
	        System.out.println("Ride completed for ID: " + ride.getId());
	    }

	    
	    public List<Ride> getRideHistory() {
	        return rides;
	    }

}
