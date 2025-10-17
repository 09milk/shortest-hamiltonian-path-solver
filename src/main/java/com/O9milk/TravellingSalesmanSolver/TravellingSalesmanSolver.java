package com.O9milk.TravellingSalesmanSolver;

import java.util.List;
import java.util.Map;

import com.O9milk.HeldKarpAlgorithm.HeldKarpAlgorithm;
import com.O9milk.Util.Graph;
import com.O9milk.Util.Node;

public class TravellingSalesmanSolver {

    public Graph graph;

    public TravellingSalesmanSolver() {
        graph = new Graph();
    }

    public TravellingSalesmanSolver(Graph graph) {
        this.graph = graph;
    }

    public List<Node> solve() {
        List<String> path = new HeldKarpAlgorithm(graph).solve();
        Map<String, Node> nodes = graph.getNodes();
        return path.stream().map(name -> nodes.get(name)).toList();
    }

}
