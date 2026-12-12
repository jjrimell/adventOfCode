package cc.rimell.adventOfCode.Y2026.D02;

import cc.rimell.adventOfCode.util.AbstractPuzzle;

public class Two extends AbstractPuzzle{

    private Path path;

    public Two() {
        super(2);
        path = new Path();
        part1();
        part2();
    }
    
    public void part1() {
        long distance = 0;


        String input = input1Lines[0];

        char lastChar = 'r';
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            int nextDistance = path.distance(lastChar, c);
            distance += nextDistance;
            lastChar = c;
        }

        System.out.println("Total distance: " + distance);
    }
    
    public void part2() {
        long distance = 0;
        String input = input1Lines[0];
        Program program = new Program(path, input);
        program.printCounts();

        char lastChar = 'r';
        for (int i = 0; i < input.length(); i++) {
            
            if (program.getCount(lastChar)>0) {
                distance +=6;
                program.useChar(lastChar);
            } else {
                char[] available = program.getAvailableInstructions();
                int possibleDistance = 0;
                char bestNextChar = 'r';
                for (int j = 0; j < available.length; j++) {
                    char c = available[j];
                    if (path.distance(lastChar, c) > possibleDistance) {
                        possibleDistance = path.distance(lastChar, c);
                        bestNextChar = c;
                    }
                }
                distance += possibleDistance;
                program.useChar(bestNextChar);
                lastChar = bestNextChar;
            }
        }
        System.out.println("Total distance: " + distance);
    }
}
