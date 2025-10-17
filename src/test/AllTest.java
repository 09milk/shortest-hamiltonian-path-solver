package test;

import test.Util.AbstractUnitTest;

public class AllTest extends AbstractUnitTest {

    public static void main(String[] args) {

        AssertTest.main(args);
        NodeTest.main(args);
        GraphTest.main(args);
        HeldKarpAlgorithmTest.main(args);
        ShortestHamiltonianPathSolverTest.main(args);

        log("Completed All tests");
    }
}
