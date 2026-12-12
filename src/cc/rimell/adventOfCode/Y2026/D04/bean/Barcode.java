package cc.rimell.adventOfCode.Y2026.D04.bean;

public class Barcode {
    private String barcode = null;

    public Barcode (String barcode) {
        this.barcode = barcode;
    }

    public String get() {
        return barcode;
    }

    public Barcode (Barcode input, char newChar, int index) {
        this.barcode = "";
        if ( index >0 ) {
            this.barcode +=  input.barcode.substring(0,index);
        }
        this.barcode += newChar ;
        if ( input.barcode.length() > (index+1) ) {
            this.barcode +=  input.barcode.substring(index+1);
        }
    }
    public int length() {
        return barcode.length();
    }

    public char charAt(int index) {
        return barcode.charAt(index);
    }

    public String stem (int length) {
        return barcode.substring(0,length);
    }

    public boolean hasRepeatingPattern (String pattern) {
        String testPattern = "";
        for (int x=0;x<(barcode.length()/pattern.length())+1;x++) {
            testPattern +=pattern;
        }
        testPattern = testPattern.substring(0,barcode.length());

        return barcode.equals(testPattern);
    }

    public String getKnownColours() {
        String colourList = "roygbv";
        String output = "";
        for (int x=0;x<colourList.length();x++) {
            for (int y=0;y<barcode.length();y++) {
                if (colourList.charAt(x) == barcode.charAt(y)) {
                    output += colourList.charAt(x);
                    break;
                }
            }
        }
        return output;
    }
}
