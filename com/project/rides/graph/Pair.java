package com.project.rides.graph;
import com.project.rides.model.Location;
public class Pair {
	 	private Location node;
	    private int distance;

	    public Pair(Location node, int distance) {
	        this.node = node;
	        this.distance = distance;
	    }

	    public Location getNode() {
	        return node;
	    }

	    public int getDistance() {
	        return distance;
	    }
	

}
