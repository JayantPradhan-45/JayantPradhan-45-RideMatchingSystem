package com.project.rides.graph;
import java.util.*;

import com.project.rides.model.Location;
import com.project.rides.util.DistanceCalculator;

public class CityGraph {
	HashMap<Location ,List<Pair>> adjlist = new HashMap<>();
	
	public void addEdge(Location a , Location b) {
		if(!adjlist.containsKey(a)) {
			adjlist.put(a,new ArrayList<>());
		}
		if(!adjlist.containsKey(b)) {
			adjlist.put(b,new ArrayList<>());
		}
		
		int distance = DistanceCalculator.calculateDistance(a, b); 
		adjlist.get(a).add(new Pair(b,distance));
		adjlist.get(b).add(new Pair(a,distance));
	}
	
	
	public HashMap<Location,Integer> dijkstra(Location start){
		HashMap<Location,Integer> map = new HashMap<>();
		for (Location loc : adjlist.keySet()) {
		    map.put(loc, Integer.MAX_VALUE);
		}
		map.put(start, 0);
		PriorityQueue<Pair> pq = new PriorityQueue<>(Comparator.comparingInt(Pair::getDistance));
		pq.add(new Pair(start, 0));
		HashSet<Location> visited = new HashSet<>();
		
		while(!pq.isEmpty()) {
		    Pair current = pq.poll();           // queue se sabse chhota distance wala node
		    Location currentNode = current.getNode();
		    int currentDist = current.getDistance();

		    if(visited.contains(currentNode)) continue;   // already processed
		    visited.add(currentNode);

		    // neighbors check karo
		    for(Pair neighborPair : adjlist.get(currentNode)) {
		    	Location neighbor = neighborPair.getNode();
		    	int edgeWeight = neighborPair.getDistance();

		        if(!visited.contains(neighbor)) {
		            int newDist = currentDist + edgeWeight;
		            if(newDist < map.get(neighbor)) {
		                map.put(neighbor, newDist);
		                pq.add(new Pair(neighbor, newDist));
		            }
		        }
		    }
		}
		return map;
		
		
	}
	

}
