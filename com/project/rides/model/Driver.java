package com.project.rides.model;

public class Driver {
	private String id;
	private String name;
	private Location location;
	private boolean available;
	public Driver(String id , String name ,Location location, boolean available){
		this.id=id;
		this.name=name;
		this.location = location;
		this.available=available;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id=id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name=name;
	}
	public Location getLocation() {
		return location;
	}
	public void setLocation(Location location) {
		this.location=location;
	}
	public boolean isAvailable() {
		return available;
	}
	public void setAvailable(boolean available) {
		this.available=available;
	}
	

}
