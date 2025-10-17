package com.O9milk.HeldKarpAlgorithm;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import com.O9milk.Util.Graph;

public class HeldKarpAlgorithm {

    private Graph graph;

    // private Map<String, Integer> name2num;
    private Map<Integer, String> num2name;

    private Map<PathKey, PathLen> nodePathMap;

    public HeldKarpAlgorithm(Graph graph) {
        this.graph = graph;
        num2name = new HashMap<>();
        nodePathMap = new HashMap<>();
    }

    public List<String> solve() {

        int count = 0;
        for (String nodeName : graph.getNodes().keySet()) {
            count++;
            num2name.put(count, nodeName);
        }

        // Special case for graph with 2 nodes of less
        if (count <= 2) {
            return new ArrayList<>(graph.getNodes().keySet());
        }

        for (int k = 2 ; k <= count ; k++) {
            nodePathMap.put(
                new PathKey(Set.of(k), k),
                new PathLen(Arrays.asList(1, k), distance(1, k))
            );
        }

        List<List<Integer>> combos = nodeCombo(count);
        for (List<Integer> nodes : combos) {
            // double minDistance = Double.POSITIVE_INFINITY;
            for (Integer k : nodes) {
                double minDistance = Double.POSITIVE_INFINITY;
                Set<Integer> nodeSet = new HashSet<>(nodes);
                Set<Integer> setWithoutK = new HashSet<>(nodeSet);
                setWithoutK.remove(k);

                for (Integer m : nodes) {
                    if (m == k) {
                        continue;
                    }

                    PathLen curPath = nodePathMap.get(new PathKey(setWithoutK, m));

                    double newDistance = curPath.length + distance(m, k);
                    if (newDistance < minDistance) {
                        minDistance = newDistance;
                        List<Integer> minDistancePath = new ArrayList<>(curPath.path);
                        minDistancePath.add(k);
                        nodePathMap.put(
                            new PathKey(nodeSet, k),
                            new PathLen(minDistancePath, minDistance)
                        );
                    }
                }
            }
        }

        double minDistance = Double.POSITIVE_INFINITY;
        List<Integer> shortestPath = new ArrayList<>();
        Set<Integer> nodeSet = new HashSet<>(combos.get(combos.size() - 1));
        for (int k=2 ; k < count ; k++) {
            PathLen curPath = nodePathMap.get(new PathKey(nodeSet, k));
            double newDistance = curPath.length + distance(k, 1);
            if (newDistance < minDistance) {
                minDistance = newDistance;
                shortestPath = new ArrayList<>(curPath.path);
            }

        }

        return shortestPath.stream().map(i -> num2name(i)).toList();
    }

    private String num2name(int num) {
        return num2name.get(num);
    }

    private double distance(int a, int b) {
        return graph.getDistance(num2name(a), num2name(b));
    }

    private static List<List<Integer>> nodeCombo(int n) {
        return nodeCombo(n, n - 1);
    }

    private static List<List<Integer>> nodeCombo(int n, int len) {
        if (len <= 2) {
            List<List<Integer>> combos = new ArrayList<>();
            for (int i = 2; i <= n - 1; i++) {
                for (int j = i + 1; j <= n; j++) {
                    List<Integer> combo = new ArrayList<>();
                    combo.add(i);
                    combo.add(j);
                    combos.add(combo);
                }
            }
            return combos;
        }

        List<List<Integer>> combos = new ArrayList<>(nodeCombo(n, len - 1));

        for (List<Integer> combo : new ArrayList<>(combos)) {
            if (combo.size() < len - 1) {
                continue;
            }
            for (int i = combo.get(len - 2) + 1; i <= n; i++) {
                List<Integer> newCombo = new ArrayList<>(combo);
                newCombo.add(i);
                combos.add(newCombo);
            }
        }
        return combos;
    }

    private class PathKey {
        public final Set<Integer> nodes;
        public final int end;

        private final int hashCode;

        public PathKey(Set<Integer> nodes, int end) {
            this.nodes = Set.of(nodes.toArray(new Integer[0]));
            this.end = end;
            this.hashCode = Objects.hash(nodes, end);
        }

        @Override
        public boolean equals(Object obj) {
            if (!(obj instanceof PathKey)) {
                return false;
            }
            PathKey pathKey = (PathKey) obj;
            return this.nodes.equals(pathKey.nodes) &&
                    this.end == pathKey.end;
        }

        @Override
        public int hashCode() {
            return hashCode;
        }
    }

    private class PathLen {
        public List<Integer> path;
        public double length;

        public PathLen(List<Integer> path, double length) {
            this.path = path;
            this.length = length;
        }
    }
}
