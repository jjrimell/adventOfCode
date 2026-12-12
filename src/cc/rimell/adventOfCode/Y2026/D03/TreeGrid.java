package cc.rimell.adventOfCode.Y2026.D03;

import cc.rimell.adventOfCode.bean.Grid;

public class TreeGrid extends Grid{
    
    public int getSquareCount (int x, int y) {
        int count = 0;

        int maxSize = grid[0].length - x-1;
        if (maxSize > grid.length - y-1) maxSize = grid.length - y;

        for (int i=1;i<=maxSize;i++) {
            if (isTreeAtCorners(x,y,i)) {
                count++;
            }
        }

        return count;

    }

    public int getSquareCountRotations (int x, int y, boolean debug) {
        int count = 0;
        //if (isTree(x,y)) {
            
            int maxSize = grid[0].length - x-1;
            if (maxSize > grid.length - y-1) maxSize = grid.length - y;

            //int maxSize = grid.length;
            for (int i=1;i<=maxSize;i++) {
                for (int j=0;j<maxSize && j<i;j++) {
                    if (isTreeAtCornersRotated(x,y,i,j, debug)) {

                        count++;
                    }
                }
            }
      //  }
        return count;

    }

    private boolean isTreeAtCorners(int x, int y, int size) {
        return isTree(x, y) &&
               isTree(x, y+size) &&
               isTree(x+size, y) &&
               isTree(x+size, y+size);
               
    }

        private boolean isTreeAtCornersRotated(int x, int y, int size, int clockwiseRotation, boolean debug) {
            boolean one = isTree(x+clockwiseRotation, y);
            boolean two = isTree(x, y+size-clockwiseRotation);
            boolean three = isTree(x+size, y+clockwiseRotation);
            boolean four =  isTree(x+size-clockwiseRotation, y+size);
            if (debug && one && two && three && four) {
                 System.out.print("size="+size+": rotate="+clockwiseRotation+" ("+(x+clockwiseRotation)+","+y+"),");
                 System.out.print("("+(x)+","+(y+size-clockwiseRotation)+"),");
                 System.out.print("("+(x+size)+","+(y+clockwiseRotation)+"),");
                 System.out.print("("+(x+size-clockwiseRotation)+","+(y+size)+")\n");
            }
            return one && two && three && four;
     //   return isTree(x, y) &&
      //         isTree(x-clockwiseRotation, y+size-clockwiseRotation) &&
       //        isTree(x+size-clockwiseRotation, y+clockwiseRotation) &&
        //       isTree(x+size-clockwiseRotation, y+size+clockwiseRotation);
               
    }

    private boolean isTree(int x, int y) {
        if (x>=0&&x<getWidth() && y>=0 && y < getHeight())
            return getChar(x, y)=='#';
        else
            return false;
    }
}
