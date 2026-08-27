package org.example;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class dijkstraImpl<T> implements Graph<T>{


    @Override
    public void traverse(Vertex<T> startVertex) {
        Map<Vertex<T>, Integer> distances = new HashMap<>();
        distances.put(startVertex, 0);
        PriorityQueue<Vertex<T>> pq =
                new PriorityQueue<>(Comparator.comparingInt(v -> distances.getOrDefault(v, Integer.MAX_VALUE)));


        pq.add(startVertex);
        while (!pq.isEmpty()) {
            Vertex<T> current = pq.poll();
            current.visited = true;

            for (Edge<T> edge : current.neighbours) {
                Vertex<T> neighbor =  edge.target;
                if (!neighbor.visited) {
                    int newDist = distances.get(current) + edge.weight;
                    if (newDist < distances.getOrDefault(neighbor, Integer.MAX_VALUE)) {
                        distances.put(neighbor, newDist);
                        pq.add(neighbor);
                    }
                }
            }
        }
        distances.forEach((vertex, distance) ->
                System.out.println("Vertex " + vertex.data + " → Distance: " + distance)
        );


    }
}
