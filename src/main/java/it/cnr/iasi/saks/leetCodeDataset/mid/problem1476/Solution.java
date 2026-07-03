/**
 ** WARNING
 ** This Class Requires further analysis. 
 ** It is not clear how to test it. Consider also its textual description of the problem.
**/
package it.cnr.iasi.saks.leetCodeDataset.mid.problem1476;

public class Solution {
    int[][] rect;
    public Solution(int[][] rectangle) {
        rect = rectangle;
    }
    
    public void updateSubrectangle(int row1, int col1, int row2, int col2, int newValue) {
        for(int r = row1; r <= row2; r++) {
            for(int c = col1; c <= col2; c++ ) {
                rect[r][c] = newValue;
            }
        }
    }
    
    public int getValue(int row, int col) {
        return rect[row][col];
    }
}
