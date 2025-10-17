package test;

import com.O9milk.Util.Graph;
import com.O9milk.Util.Node;

import test.Util.AbstractUnitTest;
import test.Util.Assert;

public class GraphTest extends AbstractUnitTest {

    public static void main(String[] args) {

        log("Test simple 3,4,5 triangle on graph with diestance");
        Graph graph = new Graph();
        graph
            .addNode(new Node("a")
                .setDimension("x", 0)
                .setDimension("y", 3))
            .addNode(new Node("b")
                .setDimension("x", 4)
                .setDimension("y", 0))
            .addNode(new Node("c")
                .setDimension("x", 0)
                .setDimension("y", 0));
        Assert.equal(graph.getDistance("a", "b"), 5);
        Assert.equal(graph.getDistance("a", "c"), 3);
        Assert.equal(graph.getDistance("b", "c"), 4);
        Assert.equal(graph.getDistance("b", "a"), 5);
        Assert.equal(graph.getDistance("c", "a"), 3);
        Assert.equal(graph.getDistance("c", "b"), 4);


        log("Completed Graph tests");
        log("------------------------------");
    }
}
