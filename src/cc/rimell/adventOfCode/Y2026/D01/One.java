package cc.rimell.adventOfCode.Y2026.D01;


import java.util.Arrays;

import cc.rimell.adventOfCode.util.AbstractPuzzle;

public class One extends AbstractPuzzle{

    public One() {
        super(1);
        part1();
    }
    
    public void part1() {
        int[][] array = new int[1000][2];
        for (int x = 0; x < 1000; x++) {
            array[x][0] = x;
            array[x][1] = 0;
        }
        for (String line : input1Lines) {
            int value = Integer.parseInt(line);
            array[value][1] = array[value][1] + 1;
        }
        Arrays.sort(array, (a, b) -> Integer.compare(b[1], a[1]));
        for (int x = 0; x < 1000; x++) {
            if (array[x][1] > 0) {
                System.out.println(array[x][0] + " : " + array[x][1]);
            }
        }
        long output1 = 1;
        for (int x = 0; x < 3; x++) {
            output1 *= array[x][0];
        }
        System.out.println("Output1: " + output1);   
        
        long output2 = 1;
        int count = 0;
        for (int x = 999; x >=0 && count < 3; x--) {
            if(array[x][1] > 0) {
              output2 *= array[x][0];
              count++;
            }
        }
        System.out.println("Output2: " + output2);  

    }
}
