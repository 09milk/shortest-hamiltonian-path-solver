package com.O9milk.ShortestHamiltonianPathSolver;

import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

import com.O9milk.HeldKarpAlgorithm.HeldKarpAlgorithm;
import com.O9milk.Util.Graph;
import com.O9milk.Util.Node;

public class ShortestHamiltonianPathSolver {

    public Graph graph;

    private static final String SPECIAL_NODE_NAME = "SPECIAL_NODE_NAME";
    private static final String SPECIAL_DIMENSION = "SPECIAL_DIMENSION";

    public ShortestHamiltonianPathSolver() {
        graph = new Graph();
    }

    public ShortestHamiltonianPathSolver(Graph graph) {
        this.graph = graph;
    }

    public List<Node> solve() {
        Graph reducedGraph = new ReducedGraph(graph);
        Queue<String> path = new LinkedList<>(new HeldKarpAlgorithm(reducedGraph).solve());


        while (!path.peek().equals(SPECIAL_NODE_NAME)) {
            path.add(path.poll());
        }

        Map<String, Node> nodes = reducedGraph.getNodes();
        return path
            .stream()
            .filter(name -> !name.equals(SPECIAL_NODE_NAME))
            .map(name -> nodes.get(name))
            .toList();
    }

    public static class ReducedGraph extends Graph{

        public ReducedGraph(Graph graph) {
            super(graph);
            this.addNode(new Node(SPECIAL_NODE_NAME).setDimension(SPECIAL_DIMENSION, 0));
        }

        @Override
        protected double calculateDistance(Node node1, Node node2) {
            if (isSpecialNode(node1) || isSpecialNode(node2)) {
                return 0;
            }
            return super.calculateDistance(node1, node2);
        }

        private static boolean isSpecialNode(Node node) {
            return node.getNmae().equals(SPECIAL_NODE_NAME);
        }
    }
}
