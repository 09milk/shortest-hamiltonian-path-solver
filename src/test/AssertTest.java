package test;

import java.util.List;

import test.Util.AbstractUnitTest;
import test.Util.Assert;

public class AssertTest extends AbstractUnitTest {

    public static void main(String[] args) {

        boolean failedBasicAssertTest = false;

        log("Start basic Assert test");

        Assert.printLog = false;

        if( Assert.true_(false)) {
            log("Failed Assert test 'Assert.true_(false)'");
            failedBasicAssertTest = true;
        }

        if(!Assert.true_(true)) {
            log("Failed Assert test '!Assert.true_(true)'");
            failedBasicAssertTest = true;
        }

        if(Assert.equal('a', 'b')) {
            log("Failed Assert test 'Assert.equal('a', 'b')'");
            failedBasicAssertTest = true;
        }

        if(!Assert.equal('a', 'a')) {
            log("Failed Assert test '!Assert.equal('a', 'a')'");
            failedBasicAssertTest = true;
        }

        if(Assert.equal(123, 321)) {
            log("Failed Assert test 'Assert.equal(123, 321)'");
            failedBasicAssertTest = true;
        }

        if(!Assert.equal(123, 123)) {
            log("Failed Assert test '!Assert.equal(123, 123)'");
            failedBasicAssertTest = true;
        }

        if(failedBasicAssertTest) {
            Assert.printLog = true;
            return;
        }

        log("Completed Basic Assert tests");


        log("Test equalUndirectedPath() with 2 equal lists");
        Assert.true_(Assert.equalUndirectedPath(List.of(1,2,3,4,5), List.of(1,2,3,4,5)));

        log("Test equalUndirectedPath() with reversed list");
        Assert.true_(Assert.equalUndirectedPath(List.of(1,2,3,4,5), List.of(5,4,3,2,1)));

        log("Test equalUndirectedPath() with scrambled list");
        Assert.true_(!Assert.equalUndirectedPath(List.of(1,2,3,4,5), List.of(1,5,4,3,2)));

        log("Test equalUndirectedPath() with 2nd list last element equal 1st list first element");
        Assert.true_(!Assert.equalUndirectedPath(List.of(1,2,3,4,5), List.of(5,1,4,3,2)));


        Assert.printLog = true;
        log("Completed Assert tests");
        log("------------------------------");
    }
}
