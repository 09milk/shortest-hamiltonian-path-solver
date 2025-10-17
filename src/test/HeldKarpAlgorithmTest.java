package test;

import java.lang.reflect.Method;
import java.util.List;

import com.O9milk.HeldKarpAlgorithm.HeldKarpAlgorithm;
import com.O9milk.Util.Node;

import test.Util.AbstractUnitTest;
import test.Util.Assert;

import com.O9milk.Util.Graph;

public class HeldKarpAlgorithmTest extends AbstractUnitTest {

    public static void main(String[] args) {

        log("Test node combo generator");
        try {
            Method nodeCombo = HeldKarpAlgorithm.class.getDeclaredMethod("nodeCombo", int.class);
            nodeCombo.setAccessible(true);

            @SuppressWarnings("unchecked")
            List<List<Integer>> combos = (List<List<Integer>>) nodeCombo.invoke(null, 5);
            Assert.equal(combos, List.of(
                List.of(2, 3),
                List.of(2, 4),
                List.of(2, 5),
                List.of(3, 4),
                List.of(3, 5),
                List.of(4, 5),
                List.of(2, 3, 4),
                List.of(2, 3, 5),
                List.of(2, 4, 5),
                List.of(3, 4, 5),
                List.of(2, 3, 4, 5)
            ));

        } catch (Exception e) {
            e.printStackTrace();
        }

        log("Test no node in graph");
        Assert.equal(new HeldKarpAlgorithm(new Graph()).solve(), List.of());

        log("Test 1 node in graph");
        Assert.equal(
            new HeldKarpAlgorithm(
                new Graph().addNode(new Node("A"))
            ).solve(), List.of("A")
        );

        log("Test 2 node in graph");
        Assert.equal(
            new HeldKarpAlgorithm(
                new Graph()
                    .addNode(new Node("A"))
                    .addNode(new Node("B"))
            ).solve(), List.of("A", "B")
        );


        log("Test a simple path");
        Graph graph1 = new Graph()
            .addNode(new Node("A").setDimension("x",  -4).setDimension("y", 10))
            .addNode(new Node("B").setDimension("x",   2).setDimension("y", 10))
            .addNode(new Node("C").setDimension("x",   8).setDimension("y",  6))
            .addNode(new Node("D").setDimension("x",   6).setDimension("y", -2))
            .addNode(new Node("E").setDimension("x",  -2).setDimension("y", -6))
            .addNode(new Node("F").setDimension("x",  -6).setDimension("y", -2))
            .addNode(new Node("G").setDimension("x", -10).setDimension("y",  2))
            .addNode(new Node("H").setDimension("x",  -8).setDimension("y",  8));
        HeldKarpAlgorithm algo1 = new HeldKarpAlgorithm(graph1);
        List<String> path1 = algo1.solve();
        Assert.equal(path1, List.of("A", "H", "G", "F", "E", "D", "C", "B"));



        log("Test a simple circle with middle point");
        Graph graph2 = new Graph()
            .addNode(new Node("A").setDimension("x",   0   ).setDimension("y",   0   ))
            .addNode(new Node("B").setDimension("x", -10   ).setDimension("y",   0   ))
            .addNode(new Node("C").setDimension("x",  -7.16).setDimension("y",   6.98))
            .addNode(new Node("D").setDimension("x",   0   ).setDimension("y",  10   ))
            .addNode(new Node("E").setDimension("x",   7.33).setDimension("y",   6.81))
            .addNode(new Node("F").setDimension("x",  10   ).setDimension("y",   0   ))
            .addNode(new Node("G").setDimension("x",   7.52).setDimension("y",  -6.59))
            .addNode(new Node("H").setDimension("x",   0   ).setDimension("y", -10   ));
        HeldKarpAlgorithm algo2 = new HeldKarpAlgorithm(graph2);
        List<String> path2 = algo2.solve();
        Assert.equal(path2, List.of("A", "H", "G", "F", "E", "D", "C", "B"));



        log("Test a rectangle with points scrambled");
        Graph graph3 = new Graph()
            .addNode(new Node("A").setDimension("x", -9).setDimension("y",  6))
            .addNode(new Node("B").setDimension("x",  8).setDimension("y",  6))
            .addNode(new Node("C").setDimension("x",  8).setDimension("y", -8))
            .addNode(new Node("D").setDimension("x", -9).setDimension("y", -8))
            .addNode(new Node("E").setDimension("x", -9).setDimension("y", -2))
            .addNode(new Node("F").setDimension("x", -4).setDimension("y",  6))
            .addNode(new Node("G").setDimension("x",  8).setDimension("y", -2))
            .addNode(new Node("H").setDimension("x",  2).setDimension("y", -8));
        HeldKarpAlgorithm algo3 = new HeldKarpAlgorithm(graph3);
        List<String> path3 = algo3.solve();
        Assert.equal(path3, List.of("A", "F", "B", "G", "C", "H", "D", "E"));


        log("Completed HeldKarpAlgorithm tests");
        log("------------------------------");
    }
}
