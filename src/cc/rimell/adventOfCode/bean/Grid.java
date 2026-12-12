package cc.rimell.adventOfCode.bean;

public class Grid {

    protected char[][]grid ;
    public Grid () {
    }

    public int getWidth() {
        return grid[0].length;
    }

    public int getHeight() {
        return grid.length;
    }

    public void setFromStringArray(String[] source) {
        grid = new char[source.length][source[0].length()];
        for (int i=0;i<source.length;i++) {
            String line = source[i];
            for (int j=0;j<line.length();j++) {
                setChar(i,j,line.charAt(j));
            }
        }
    }

    public char getChar(int x, int y) {
        return grid[y][x];
    }
    public void setChar(int x, int y, char c) {
        grid[y][x] = c;
    }

    public void printGrid() {
        StringBuffer sb = new StringBuffer(grid[0].length*(grid.length+1)+5);
        for (int i=0;i<grid.length;i++) {
            char[] line = grid[i];
            for (int j=0;j<line.length;j++) {
                sb.append(line[j]);
            }
            sb.append('\n');
        }
        sb.append('\n');
        System.out.print(sb.toString());
    }
}
