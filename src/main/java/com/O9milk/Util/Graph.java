package com.O9milk.Util;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Graph {

    private Map<String, Node> nodes;

    private Map<Key, Double> adjacencyDistance;

    public Graph() {
        this.nodes = new HashMap<>();
        this.adjacencyDistance = new HashMap<>();
    }

    public Graph(Graph graph) {
        this.nodes = new HashMap<>(graph.getNodes());
        this.adjacencyDistance = new HashMap<>(graph.adjacencyDistance);
    }

    public Map<String, Node> getNodes() {
        return nodes;
    }

    public Graph setNodes(Map<String, Node> nodes) {
        this.nodes = nodes;
        return this;
    }

    public Graph addNode(Node node) {
        getNodes().put(node.getNmae(), node);
        return this;
    }

    public double getDistance(String name1, String name2) {
        return getDistance(getNodes().get(name1), getNodes().get(name2));
    }

    public double getDistance(Node node1, Node node2) {
        Key key = new Key(node1.getNmae(), node2.getNmae());
        if (!adjacencyDistance.containsKey(key)) {
            double distance = calculateDistance(node1, node2);
            adjacencyDistance.put(key, distance);
        }
        return adjacencyDistance.get(key);
    }

    protected double calculateDistance(Node node1, Node node2) {
        return node1.getDistance(node2);
    }

    protected class Key {
        public final String nodeName1;
        public final String nodeName2;

        private final int hashCode;

        public Key(String nodeName1, String nodeName2){
            this.nodeName1 = nodeName1;
            this.nodeName2 = nodeName2;
            if (nodeName1.compareTo(nodeName2) > 0) {
                this.hashCode = Objects.hash(nodeName1, nodeName2);
            } else {
                this.hashCode = Objects.hash(nodeName2, nodeName1);
            }
        }

        @Override
        public boolean equals(Object obj) {
            if (! (obj instanceof Key)) {
                return false;
            }
            Key key = (Key) obj;
            return
                (this.nodeName1.equals(key.nodeName1) && this.nodeName2.equals(key.nodeName2)) ||
                (this.nodeName1.equals(key.nodeName2) && this.nodeName2.equals(key.nodeName1));
        }

        @Override
        public int hashCode() {
            return hashCode;
        }
    }
}
