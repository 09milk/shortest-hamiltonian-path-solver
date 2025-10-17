package com.O9milk.Util;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Node {

    private String name;
    private Map<String, Double> coordinate;
    private Double length;

    public Node(String name){
        setName(name);
        setCoordinates(new HashMap<>());
    }

    public Node(String name, Map<String, Double> coordinate) {
        setName(name);
        setCoordinates(coordinate);
    }

    public Node(Node node) {
        setName(name);
        setCoordinates(coordinate);
        length = node.length;
    }

    public String getNmae() {
        return name;
    }

    public Node setName(String name) {
        this.name = name;
        return this;
    }

    public Map<String, Double> getCoordinate() {
        return coordinate;
    }

    public Node setCoordinates(Map<String, Double> coordinate) {
        this.coordinate = coordinate;
        this.length = null;
        return this;
    }

    public Node setDimension(String name, double length) {
        Map<String, Double> coordinate = getCoordinate();
        coordinate.put(name, length);
        this.length = null;
        return this;
    }

    public double getLength() {
        if (length != null) {
            return length;
        }
        return length = getEuclideanDistance(
            coordinate.keySet(),
            coordinate,
            Map.of()
        );
    }

    public boolean isValid() {
        return name != null && coordinate != null;
    }

    public double getDistance(Node node2) {
        Node node1 = this;
        if (!node1.getClass().equals(node2.getClass())) {
            return -1;
        }
        if (!(node1.isValid() && node2.isValid())) {
            return -1;
        }

        HashSet<String> dimensions = new HashSet<>();
        dimensions.addAll(node1.getCoordinate().keySet());
        dimensions.addAll(node2.getCoordinate().keySet());

        Map<String, Double> node1Coor = node1.getCoordinate();
        Map<String, Double> node2Coor = node2.getCoordinate();

        return this.getDistanceWithNode(dimensions, node1Coor, node2Coor, node2);
    }

    protected double getDistanceWithNode(
        Set<String> dimensions,
        Map<String, Double> node1Coor,
        Map<String, Double> node2Coor,
        Node node2
    ) {
        return this.getDistance(dimensions, node1Coor, node2Coor);
    }

    protected double getDistance(
        Set<String> dimensions,
        Map<String, Double> node1Coor,
        Map<String, Double> node2Coor
    ) {
        return Node.getEuclideanDistance(dimensions, node1Coor, node2Coor);
    }

    public static double getEuclideanDistance(Node node1, Node node2) {
        return new Node(node1).getDistance(new Node(node2));
    }

    public static double getEuclideanDistance(
        Set<String> dimensions,
        Map<String, Double> node1Coor,
        Map<String, Double> node2Coor
    ) {
        double distance = 0;

        for (String dimension : dimensions) {
            Double d1Len = node1Coor.getOrDefault(dimension, (double) 0);
            Double d2Len = node2Coor.getOrDefault(dimension, (double) 0);
            distance += Math.pow(d1Len - d2Len, 2);
        }
        distance = Math.sqrt(distance);

        return distance;
    }

    @Override
    public String toString() {
        return "Node(\"" + name + "\")";
    }
}
