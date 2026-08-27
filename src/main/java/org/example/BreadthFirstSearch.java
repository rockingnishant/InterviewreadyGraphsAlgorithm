package org.example;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

public class BreadthFirstSearch<T> implements Graph<T> {

    @Override
    public void traverse(Vertex<T> startVertex) {
        Queue<Vertex<T>> queue = new LinkedList<Vertex<T>>();
        queue.add(startVertex);
        while (!queue.isEmpty()){

            Vertex<T> currentVertex = queue.remove();
            if (!currentVertex.visited){
                System.out.print("   " + currentVertex.getData());
            }
            for (Edge<T> edge : currentVertex.getNeighbours()) {
                Vertex<T> neighbor = edge.target;
                queue.add(neighbor);
            }


        }

    }
}
