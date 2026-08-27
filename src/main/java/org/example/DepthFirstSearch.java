package org.example;

import java.util.ArrayDeque;
import java.util.Deque;

public class DepthFirstSearch<T> implements Graph<T>{
    @Override
    public void traverse(Vertex<T> startVertex) {
        Deque<Vertex<T>> deque= new ArrayDeque<>();
        deque.push(startVertex);
        while (!deque.isEmpty()){
              Vertex<T> currentVertex = deque.pop();
              if (!currentVertex.visited){
                  System.out.print("   " + currentVertex.getData());
              }
           for(int i= currentVertex.getNeighbours().size()-1;i>=0;i--) {
               deque.push(currentVertex.getNeighbours().get(i).target);
           }


        }
    }
}
