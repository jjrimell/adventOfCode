package cc.rimell.adventOfCode.Y2026.D03;

import java.io.IOException;

import cc.rimell.adventOfCode.util.AbstractPuzzle;

public class Three extends AbstractPuzzle {
    

    public Three() {
        super(3);
        try {
            /* 
            runTest(1, getTestData(1));
            runTest(2, getTestData(2));
            runTest(3, getTestData(3));
            runTest(4, getTestData(4));
            runTest(5, getTestData(5));
            runTest(6, getTestData(6));
            runTest(7, getTestData(7));
            runTest(8, getTestData(8));
            runTest(9, getTestData(9));
            runTest(10, getTestData(10));

            runTestWithRotation(1, getTestData(1));
            */
            runTestWithRotation(11, getTestData(11));
            runTestWithRotation(12, getTestData(12));
            runTestWithRotation(13, getTestData(13));
            runTestWithRotation(14, getTestData(14),true);
            runTestWithRotation(15, getTestData(15));
            runTestWithRotation(16, getTestData(16));
            runTestWithRotation(17, getTestData(17));
        } catch (IOException io) {
            System.out.print("Error with "+ io.getMessage());
        }
        //part1();
        part2();
    }
    

    public void runTest(int testId, String[] testlines) {
        TreeGrid grid = new TreeGrid();
        grid.setFromStringArray(testlines);
        long squareCount = 0;
        for (int y=0;y<grid.getHeight();y++) {
            for (int x=0;x<grid.getWidth();x++) {
                squareCount+=grid.getSquareCount(x,y);
            }
        }
        System.out.println("Test id:" + testId + ": Square Count=" + squareCount);
    }

    public void runTestWithRotation(int testId, String[] testlines) {
        runTestWithRotation(testId, testlines, false);
    }
    public void runTestWithRotation(int testId, String[] testlines, boolean debug) {
        TreeGrid grid = new TreeGrid();
        grid.setFromStringArray(testlines);
        long squareCount = 0;
        for (int y=0;y<grid.getHeight();y++) {
            for (int x=0;x<grid.getWidth();x++) {
                squareCount+=grid.getSquareCountRotations(x,y,debug);
            }
        }
        System.out.println("Test id:" + testId + ": Square Count=" + squareCount);
    }

    public void part1() {
        runTest(111, input1Lines);
    }

    public void part2() {
        runTestWithRotation(222, input1Lines);
    }
}
