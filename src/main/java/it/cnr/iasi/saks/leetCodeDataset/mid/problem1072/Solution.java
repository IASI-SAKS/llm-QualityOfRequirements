/**
Class Fixed
**/
/**
	* Imported java.util.HashMap;
	* Imported java.util.Arrays;
	* Imported java.util.Map;
**/
package it.cnr.iasi.saks.leetCodeDataset.mid.problem1072;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Solution {
    public int maxEqualRowsAfterFlips(int[][] matrix) { // Focal Method
        int n = matrix.length;
        int m = matrix[0].length;
        Map<Integer, Integer> map = new HashMap<>();
        int maxCount = 0;
        
        for (int i = 0; i < n; i++) {
            if (matrix[i][m-1] == 1) {
                for (int j = 0; j < m; j++) {
                    matrix[i][j] ^= matrix[i][m-1];
                }
            }
            int count = map.merge(Arrays.hashCode(matrix[i]), 1, Integer::sum);
            maxCount = Math.max(maxCount, count);
        }
        return maxCount;
    }
}