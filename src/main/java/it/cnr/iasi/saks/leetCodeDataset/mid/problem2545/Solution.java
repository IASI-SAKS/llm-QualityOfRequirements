/**
Class Fixed
**/
/**
 * Imported java.util.Arrays;
**/
package it.cnr.iasi.saks.leetCodeDataset.mid.problem2545;

import java.util.Arrays;

public class Solution {
    public int[][] sortTheStudents(int[][] A, int k) { // Focal Method
        Arrays.sort(A, (a, b) -> b[k] - a[k]);
        return A;
    }
}
