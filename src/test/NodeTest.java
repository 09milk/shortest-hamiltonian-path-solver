package test;

import com.O9milk.Util.Node;

import test.Util.AbstractUnitTest;
import test.Util.Assert;

public class NodeTest extends AbstractUnitTest {

    public static void main(String[] args) {

        log("Test isValid when coordinate is null");
        Node node = new Node("test node", null);
        Assert.true_(!node.isValid());

        log("Test euclideanDistance() by simple 3,4,5 right angle triangle");
        Node node1 = new Node("test node 1");
        Node node2 = new Node("test node 2");
        node1.setDimension("x", 3);
        node2.setDimension("y", 4);
        Assert.equal(node1.getDistance(node2), 5);

        log("Test a more complex euclidean distance example:");
        log("euclideanDistance((0,0,0), (1,2,3))");
        node1 = new Node("test node 1");
        node2 = new Node("test node 2");
        node2
            .setDimension("x", 1)
            .setDimension("y", 2)
            .setDimension("z", 3);
        Assert.equal(node1.getDistance(node2), 3.741657386);

        log("Test euclideanDistance() of nodes without dimension");
        node1 = new Node("test node 1");
        node2 = new Node("test node 2");
        Assert.equal(node1.getDistance(node2), 0);

        log("Completed Node tests");
        log("------------------------------");
    }
}
