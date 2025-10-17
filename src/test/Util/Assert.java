package test.Util;

import java.util.ArrayDeque;
import java.util.List;

public class Assert {

    public static final double EPSILON = 1e-6;

    public static boolean printLog = true;

    public static boolean true_(boolean actual) {
        if (!actual) {
            log(true, actual);
            return false;
        }
        return true;
    }

    public static boolean equal(Object actual, Object expected) {
        if (!expected.equals(actual)) {
            log(expected, actual);
            return false;
        }
        return true;
    }

    public static boolean equal(double actual, double expected) {
        if (!(Math.abs(expected - actual) < EPSILON)) {
            log(expected, actual);
            return false;
        }
        return true;
    }

    public static <T1, T2> boolean equalUndirectedPath(List<T1> actual, List<T2> expected) {
        if (expected.equals(actual)) {
            return true;
        }
        ArrayDeque<Object> actualQueue = new ArrayDeque<>(actual);
        ArrayDeque<Object> expectedQueue = new ArrayDeque<>(expected);
        while (actualQueue.peekFirst() != null) {
            if (!actualQueue.pollFirst().equals(expectedQueue.pollLast())) {
                log(expected, actual);
                return false;
            }
        }
        return true;
    }

    protected static void log(Object expected, Object actual) {
        if (printLog) {
            String log = "Expected: " + expected + ", Actual: " + actual;
            System.out.println(log);
        }
    }
}
