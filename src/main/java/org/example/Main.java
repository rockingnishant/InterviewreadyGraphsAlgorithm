package org.example;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");

        // DFS
        DepthFirstSearch<Integer> dfs = new DepthFirstSearch<>();

        //BFS
        BreadthFirstSearch<Integer> bfs = new BreadthFirstSearch<>();

        //Dijkeshtra
         dijkstraImpl<Integer> dijkstra = new dijkstraImpl<>();
        Vertex<Integer> startVertex = createGraph();
        System.out.println("-------------DFS-------------------");
        dfs.traverse(startVertex);
        System.out.println("");
        System.out.println("----------------BFS----------------");
        bfs.traverse(startVertex);
        System.out.println();
       //Create the Dijkeshtra graph
        System.out.println("----------------dijkstra----------------");
        Vertex<Integer> start = createDjGraph();
        dijkstra.traverse(start);
    }

    private static Vertex<Integer> createDjGraph() {
        Vertex<Integer> v1 = new Vertex<>(1);
        Vertex<Integer> v2 = new Vertex<>(2);
        Vertex<Integer> v3 = new Vertex<>(3);
        Vertex<Integer> v4 = new Vertex<>(4);
        Vertex<Integer> v5 = new Vertex<>(5);
        Vertex<Integer> v6 = new Vertex<>(6);

        v1.addNeighbour(v2, 4);
        v1.addNeighbour(v3, 2);
        v2.addNeighbour(v3, 5);
        v2.addNeighbour(v4, 10);
        v3.addNeighbour(v4, 3);
        v4.addNeighbour(v5, 1);


        return v1;
    }

    private static Vertex<Integer> createGraph() {
        Vertex<Integer> v1 = new Vertex<>(1);
        Vertex<Integer> v2 = new Vertex<>(2);
        Vertex<Integer> v3 = new Vertex<>(3);
        Vertex<Integer> v4 = new Vertex<>(4);
        Vertex<Integer> v5 = new Vertex<>(5);
        Vertex<Integer> v6= new Vertex<>(6);
        v1.addNeighbour(v2,0);
        v1.addNeighbour(v3,0);
        v2.addNeighbour(v4,0);
        v4.addNeighbour(v5,0);
        return v1;
    }
}