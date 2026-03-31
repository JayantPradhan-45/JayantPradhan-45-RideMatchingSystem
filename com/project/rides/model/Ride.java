package com.project.rides.model;

public class Ride {
	private String rideId;
	private Passenger passenger;
	private Driver driver;
	private Location pickupLocation;
	private Location dropLocation;
	private boolean isCompleted;
	public Ride(String rideId, Passenger passenger,  Driver driver,Location pickupLocation, Location dropLocation,
			boolean isCompleted) {
		
		this.rideId = rideId;
		this.passenger = passenger;
		this.driver=driver;
		this.pickupLocation = pickupLocation;
		this.dropLocation = dropLocation;
		this.isCompleted = isCompleted;
	}
	
	
	public String getId() {
		return rideId;
	}
	public void setId(String rideId) {
		this.rideId=rideId;
	}
	
	
	public Passenger getPassenger() {
		return passenger;
	}
	public void setPassenger(Passenger passenger) {
		this.passenger=passenger;
	}
	
	public Driver getDriver() {
		return driver;
	}
	public void setDriver(Driver driver) {
		this.driver=driver;
	}
	
	public Location getPickupLocation() {
		return pickupLocation;
	}
	public void setPickupLocation(Location pickupLocation) {
		this.pickupLocation = pickupLocation;
	}
	
	public Location getDropLocation() {
		return dropLocation;
	}
	public void setDropLocation(Location dropLocation) {
		this.dropLocation = dropLocation;
	}
	
	public boolean isCompleted() {
		return isCompleted;
		
	}
	public void setCompleted(boolean isCompleted) {
		this.isCompleted = isCompleted;
	}





	
	

}
