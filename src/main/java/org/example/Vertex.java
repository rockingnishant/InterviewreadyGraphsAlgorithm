package org.example;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Data
public class Vertex<T> {
    public boolean visited = false;
    T data;
    //public List<Vertex<T>> neighbours = new ArrayList<>();
    public List<Edge<T>> neighbours = new ArrayList<>();
    public Vertex(T i) {
        data=i;
    }
    public void addNeighbour(Vertex<T> v, int weight) {
        neighbours.add(new Edge<>(v, weight));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Vertex)) return false;
        Vertex<?> vertex = (Vertex<?>) o;
        return Objects.equals(data, vertex.data);
    }

    @Override
    public int hashCode() {
        return Objects.hash(data);
    }

}
