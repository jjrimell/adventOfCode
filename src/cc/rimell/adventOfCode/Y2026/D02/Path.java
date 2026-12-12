package cc.rimell.adventOfCode.Y2026.D02;

import java.util.Arrays;

public class Path {

    public final String PATHWAY = "roygbv";

    private int[] testOutput = new int[70];

    private int[] distanceCache = new int[70];


    public int charToIndex(char c) {
        return PATHWAY.indexOf(c);
    }

    public Path() {
        Arrays.fill(distanceCache, 0);
        testOutput[0] = 6;
        testOutput[1] = 1;
        testOutput[2] = 2;
        testOutput[3] = 3;
        testOutput[4] = 4;
        testOutput[5] = 5;
        testOutput[10] = 5;
        testOutput[11] = 6;
        testOutput[12] = 1;
        testOutput[13] = 2;
        testOutput[14] = 3;
        testOutput[15] = 4;
        testOutput[20] = 4;
        testOutput[21] = 5;
        testOutput[22] = 6;
        testOutput[23] = 1;
        testOutput[24] = 2;
        testOutput[25] = 3;

        preCacheDistances();
    }


    private void preCacheDistances() {
        for (int i = 0; i < PATHWAY.length(); i++) {
            for (int j = 0; j < PATHWAY.length(); j++) {
                int distance = distance(i, j);
                System.out.println("Distance from " + PATHWAY.charAt(i) + " to " + PATHWAY.charAt(j) + " is " + distance);
                distanceCache[i * 10 + j] = distance;
            }
        }
    }

    public int distance(char a, char b) { 
        int indexA = charToIndex(a);
        int indexB = charToIndex(b);
        return distance(indexA, indexB);
    }

    public int distance(int a, int b) {
        if(distanceCache[a * 10 + b] != 0) {
            return distanceCache[a * 10 + b];
        } else {
            if (a == b) {
                return 6;
            } else {
                int pos = a;
                int distance = 0;
                while (pos != b) {
                    pos++;
                    if (pos == PATHWAY.length()) pos = 0;
                    distance++;
                }
                return distance;
            }
        }
    }

}
