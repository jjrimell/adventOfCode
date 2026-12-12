package cc.rimell.adventOfCode.util;

import java.io.File;
import java.io.IOException;

public abstract class AbstractPuzzle {

    protected File input1;
    protected File test1;
    protected File input2;

    protected String[] input1Lines;
    protected String[] test1Lines;
    protected String[] input2Lines;

    String basePath = "";

    public AbstractPuzzle(int puzzleID) {
        this.basePath = "src/cc/rimell/adventOfCode/Y2026/D" + String.format("%02d", puzzleID) + "/input/";
        input1 = new File(basePath + "input1.txt");
        test1 = new File(basePath + "test1.txt");
        input2 = new File(basePath + "input2.txt");
        try {

            if (test1.exists()) {
                test1Lines = FileLoader.readFile(test1);
            }
            if (input1.exists()) {
                input1Lines = FileLoader.readFile(input1);
            }
            if (input2.exists()) {
                input2Lines = FileLoader.readFile(input2);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String[] getTestData(int x) throws IOException {
        return FileLoader.readFile(new File(basePath + "test"+x+".txt"));
    }

    public abstract void part1();

}
