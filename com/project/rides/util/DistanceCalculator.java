package com.project.rides.util;

import com.project.rides.model.Location;


public class DistanceCalculator {
	public static int calculateDistance(Location a, Location b) {
		int dx = Math.abs(a.getx()-b.getx());
		int dy= Math.abs(a.gety() - b.gety());	
		return dx+dy;
	}
	
}
