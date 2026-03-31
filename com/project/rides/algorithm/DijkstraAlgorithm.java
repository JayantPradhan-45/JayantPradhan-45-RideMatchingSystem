package com.project.rides.algorithm;

import java.util.*;
import com.project.rides.model.Location;
import com.project.rides.graph.Pair;

public class DijkstraAlgorithm {
	 public Map<Location, Integer> dijkstra(
	            Map<Location, List<Pair>> adjlist,
	            Location source) {

	        Map<Location, Integer> distance = new HashMap<>();

	        PriorityQueue<Pair> pq =
	                new PriorityQueue<>(Comparator.comparingInt(Pair::getDistance));

	        for (Location loc : adjlist.keySet()) {
	            distance.put(loc, Integer.MAX_VALUE);
	        }

	        distance.put(source, 0);
	        pq.add(new Pair(source, 0));

	        while (!pq.isEmpty()) {

	            Pair current = pq.poll();
	            Location currentLoc = current.getNode();
	            int currentDist = current.getDistance();

	            for (Pair neighbor : adjlist.get(currentLoc)) {

	                Location next = neighbor.getNode();
	                int newDist = currentDist + neighbor.getDistance();

	                if (newDist < distance.get(next)) {
	                    distance.put(next, newDist);
	                    pq.add(new Pair(next, newDist));
	                }
	            }
	        }

	        return distance;
	    }
	

}
