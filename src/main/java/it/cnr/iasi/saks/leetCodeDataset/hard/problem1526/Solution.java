package it.cnr.iasi.saks.leetCodeDataset.hard.problem1526;

public class Solution {
    public int minNumberOperations(int[] A) { // Focal Method
        int res = A[0];
        for (int i = 1; i < A.length; ++i)
            res += Math.max(A[i] - A[i - 1], 0);
        return res;
    }
}    
