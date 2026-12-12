package cc.rimell.adventOfCode.Y2026.D02;

import java.util.Arrays;

public class Program {
    private int[] instructionCounts = new int[6];
    private Path path;
    
    public Program(Path path, String input) {
        this.path = path;
        Arrays.fill(instructionCounts, 0);
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            instructionCounts[path.charToIndex(c)]++;
        }
           
    }

    public char[] getAvailableInstructions() {
        char[] available = new char[6];
        int count = 0;
        for (int i = 0; i < instructionCounts.length; i++) {
            if (instructionCounts[i] > 0) {
                available[count] = path.PATHWAY.charAt(i);
                count++;
            }
        }
        return Arrays.copyOf(available, count);
    }
    
    public int getCount(char c) {
        return instructionCounts[path.charToIndex(c)];
    }
    
    public void useChar(char c) {
        int index = path.charToIndex(c);
        if (instructionCounts[index] > 1) {
            instructionCounts[index]--;
        } else {
            instructionCounts[index] = 0;
        }
    }

    public void printCounts() {
        System.out.println("Instruction counts:");
        for (int i = 0; i < instructionCounts.length; i++) {
            System.out.println(path.PATHWAY.charAt(i) + ": " + instructionCounts[i]);
        }
    }
    
}
