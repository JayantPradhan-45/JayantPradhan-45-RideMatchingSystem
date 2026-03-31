package com.project.rides.service;
import java.util.*;

import com.project.rides.model.Driver;
public class DriverService {
	private List<Driver> drivers = new ArrayList<>();
	
	public void addDriver(Driver driver) {
		drivers.add(driver);  

		
	}
	public void showAllDrivers() {
		for(Driver d : drivers) {
			System.out.println("driver name -> " + d.getName());
		}
	}
	
	public List<Driver> getAvailableDrivers(){
		List<Driver> availableDrivers = new ArrayList<>();
		for(Driver d : drivers) {
			if(d.isAvailable()) {
				availableDrivers.add(d);
			}
		}
		return availableDrivers;
		
	}
	

}
