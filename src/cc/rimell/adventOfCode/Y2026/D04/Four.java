package cc.rimell.adventOfCode.Y2026.D04;

//import java.io.IOException;
import java.util.*;

import cc.rimell.adventOfCode.Y2026.D04.bean.Barcode;
import cc.rimell.adventOfCode.util.AbstractPuzzle;

public class Four extends AbstractPuzzle {

    public Four() {
        super(4);
        test();
        part1();
        part2();
    }

    public void test() {
        List<Barcode> barcodes = new ArrayList<Barcode>(test1Lines.length);

        for (int x = 0; x < test1Lines.length; x++) {
            barcodes.add(new Barcode(test1Lines[x]));
        }

        Barcode test1Barcode = barcodes.get(0);

        boolean hasRepeat = test1Barcode.hasRepeatingPattern("rgb");
        System.err.println("test 1: has repeat=" + hasRepeat);

        int total = 0;

        for (int x=0;x<barcodes.size();x++) {
            total += runTest(x,barcodes);
        }
       System.out.println("Test Total: Length="+total);
        

    }

    private final String MAXSTRING = "ddddddddddddddddddddddddddddddddddddddddddddddddddddddd";

    private int runTest(int id,List<Barcode> barcodes) {

        Barcode test3Barcode = barcodes.get(id);
        String knownChars3 = test3Barcode.getKnownColours();
        List<Barcode> possibles3 = new ArrayList<Barcode>();
        interate (possibles3, test3Barcode, 0, knownChars3);
        String mostShortestPattern3 = getShortestPattern(possibles3);

        if (mostShortestPattern3.equals(MAXSTRING)) {
            mostShortestPattern3 = test3Barcode.get();
        }
        System.out.println("Test "+id+": Length="+mostShortestPattern3.length() + ": Most Shortest ="+mostShortestPattern3);
        return mostShortestPattern3.length();
    }

    private String getShortestPattern (List<Barcode> possibles) {
        String mostShortest = MAXSTRING;

        for (Barcode nextBarcode: possibles) {
            String shortestPattern = null;
            for (int x=1;x<nextBarcode.length();x++) {
                String testString = nextBarcode.stem(x);
                if (nextBarcode.hasRepeatingPattern(testString)) {
                    shortestPattern = testString;
                    break;
                }
            }

            if (shortestPattern != null && shortestPattern.length()<mostShortest.length()) {
                mostShortest= shortestPattern;
            }
        }
        return mostShortest;
    }

    private void interate(List<Barcode> possibles, Barcode stemBarcode, int pos, String knownChars) {

        boolean foundMore = false;
        for (int x = pos; x < stemBarcode.length(); x++) {
            if (stemBarcode.charAt(x) == '?') {
                for (int y = 0; y < knownChars.length(); y++) {
                    foundMore = true;
                    interate(possibles, new Barcode(stemBarcode, knownChars.charAt(y), x), x + 1, knownChars);
                }
            }
        }
        if (!foundMore) {
            possibles.add(stemBarcode);
        }
    }

    public void part1() {
        List<Barcode> barcodes = new ArrayList<Barcode>(input1Lines.length);

        for (int x = 0; x < input1Lines.length; x++) {
            barcodes.add(new Barcode(input1Lines[x]));
        }

        int total = 0;

        for (int x=0;x<barcodes.size();x++) {
            total += runTest(x,barcodes);
        }
        System.out.println("Part1 Total: Length="+total);
    }


    public void part2() { 
        StringBuffer sb = new StringBuffer(input1Lines.length * 10);
        for (int x = 0; x < input1Lines.length; x++) {
            sb.append(input1Lines[x]);
        }
        Barcode barcode = new Barcode(sb.toString());

        List<Barcode> barcodes = new ArrayList<Barcode>(1);
        barcodes.add(barcode);

        int total = runTest(0,barcodes);
        System.out.println("Part2 Total: Length="+total);
    }

}
