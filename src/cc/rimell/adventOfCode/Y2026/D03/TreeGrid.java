package cc.rimell.adventOfCode.Y2026.D03;

import cc.rimell.adventOfCode.bean.Grid;

public class TreeGrid extends Grid{
    
    public int getSquareCount (int x, int y) {
        int count = 0;

        int maxSize = grid[0].length - x-1;
        if (maxSize > grid.length - y-1) maxSize = grid.length - y-1;



        for (int i=1;i<=maxSize;i++) {
            if (isTreeAtCorners(x,y,i)) {
                count++;
            }
        }

        return count;

    }

    private boolean isTreeAtCorners(int x, int y, int size) {
        return isTree(x, y) &&
               isTree(x, y+size) &&
               isTree(x+size, y) &&
               isTree(x+size, y+size);
               
    }

    private boolean isTree(int x, int y) {
        return getChar(x, y)=='#';
    }
}
