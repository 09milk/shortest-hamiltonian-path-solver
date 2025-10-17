package test;

import java.util.List;

import com.O9milk.Util.Node;

import test.Util.AbstractUnitTest;
import test.Util.Assert;

import com.O9milk.ShortestHamiltonianPathSolver.ShortestHamiltonianPathSolver;
import com.O9milk.Util.Graph;

public class ShortestHamiltonianPathSolverTest extends AbstractUnitTest {

    public static void main(String[] args) {

        log("Test a simple path");
        Node a1 = new Node("A-1").setDimension("x",  -4).setDimension("y", 10);
        Node b1 = new Node("B-1").setDimension("x",   2).setDimension("y", 10);
        Node c1 = new Node("C-1").setDimension("x",   8).setDimension("y",  6);
        Node d1 = new Node("D-1").setDimension("x",   6).setDimension("y", -2);
        Node e1 = new Node("E-1").setDimension("x",  -2).setDimension("y", -6);
        Node f1 = new Node("F-1").setDimension("x",  -6).setDimension("y", -2);
        Node g1 = new Node("G-1").setDimension("x", -10).setDimension("y",  2);
        Node h1 = new Node("H-1").setDimension("x",  -8).setDimension("y",  8);
        Graph graph1 = new Graph()
            .addNode(a1)
            .addNode(b1)
            .addNode(c1)
            .addNode(d1)
            .addNode(e1)
            .addNode(f1)
            .addNode(g1)
            .addNode(h1);
        ShortestHamiltonianPathSolver solver1 = new ShortestHamiltonianPathSolver(graph1);
        List<Node> path1 = solver1.solve();
        Assert.equalUndirectedPath(path1, List.of(d1, c1, b1, a1, h1, g1, f1, e1));



        log("Test a simple circle with middle point");
        Node a2 = new Node("A-2").setDimension("x",   0   ).setDimension("y",   0   );
        Node b2 = new Node("B-2").setDimension("x", -10   ).setDimension("y",   0   );
        Node c2 = new Node("C-2").setDimension("x",  -7.16).setDimension("y",   6.98);
        Node d2 = new Node("D-2").setDimension("x",   0   ).setDimension("y",  10   );
        Node e2 = new Node("E-2").setDimension("x",   7.33).setDimension("y",   6.81);
        Node f2 = new Node("F-2").setDimension("x",  10   ).setDimension("y",   0   );
        Node g2 = new Node("G-2").setDimension("x",   7.52).setDimension("y",  -6.59);
        Node h2 = new Node("H-2").setDimension("x",   0   ).setDimension("y", -10   );
        Graph graph2 = new Graph()
            .addNode(a2)
            .addNode(b2)
            .addNode(c2)
            .addNode(d2)
            .addNode(e2)
            .addNode(f2)
            .addNode(g2)
            .addNode(h2);
        ShortestHamiltonianPathSolver solver2 = new ShortestHamiltonianPathSolver(graph2);
        List<Node> path2 = solver2.solve();
        Assert.equalUndirectedPath(path2, List.of(b2, c2, d2, e2, f2, g2, h2, a2));

        log("Test a simple line");
        Node a3 = new Node("A-3").setDimension("x", 0).setDimension("y", 0);
        Node b3 = new Node("B-3").setDimension("x", 1).setDimension("y", 1);
        Node c3 = new Node("C-3").setDimension("x", 2).setDimension("y", 2);
        Node d3 = new Node("D-3").setDimension("x", 3).setDimension("y", 3);
        Node e3 = new Node("E-3").setDimension("x", 4).setDimension("y", 4);
        Node f3 = new Node("F-3").setDimension("x", 5).setDimension("y", 5);
        Node g3 = new Node("G-3").setDimension("x", 6).setDimension("y", 6);
        Graph graph3 = new Graph()
            .addNode(a3)
            .addNode(b3)
            .addNode(c3)
            .addNode(d3)
            .addNode(e3)
            .addNode(f3)
            .addNode(g3);
        ShortestHamiltonianPathSolver solver3 = new ShortestHamiltonianPathSolver(graph3);
        List<Node> path3 = solver3.solve();
        Assert.equalUndirectedPath(path3, List.of(a3, b3, c3, d3, e3, f3, g3));



        log("Test a rectangle with points scrambled and one coner (D) removed");
            Node a4 = new Node("A").setDimension("x", -9).setDimension("y",  6);
            Node b4 = new Node("B").setDimension("x",  8).setDimension("y",  6);
            Node c4 = new Node("C").setDimension("x",  8).setDimension("y", -8);
            Node e4 = new Node("E").setDimension("x", -9).setDimension("y", -2);
            Node f4 = new Node("F").setDimension("x", -4).setDimension("y",  6);
            Node g4 = new Node("G").setDimension("x",  8).setDimension("y", -2);
            Node h4 = new Node("H").setDimension("x",  2).setDimension("y", -8);
        Graph graph4 = new Graph()
            .addNode(a4)
            .addNode(b4)
            .addNode(c4)
            .addNode(e4)
            .addNode(f4)
            .addNode(g4)
            .addNode(h4);
        ShortestHamiltonianPathSolver solver4 = new ShortestHamiltonianPathSolver(graph4);
        List<Node> path4 = solver4.solve();
        Assert.equalUndirectedPath(path4, List.of(e4, a4, f4, b4, g4, c4, h4));

        log("Completed ShortestHamiltonianPathSolver tests");
        log("------------------------------");
    }
}
