package com.project.rides.model;

public class Location {
	private int x;
	private int y;
	public Location(int x , int y){
		this.x = x;
		this.y=y;
	}
	public int getx() {
		return x;
	}
	public void setx(int x) {
		this.x=x;
		
	}
	public int gety() {
		return y;
	}
	public void sety(int y) {
		this.y=y;
	}

}
