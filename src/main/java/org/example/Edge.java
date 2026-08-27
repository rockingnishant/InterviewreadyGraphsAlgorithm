package org.example;

public class Edge<T> {
    Vertex<T> target;
    int weight;

    public Edge(Vertex<T> target, int weight) {
        this.target = target;
        this.weight = weight;
    }
}
