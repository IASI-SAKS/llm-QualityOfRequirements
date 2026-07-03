package it.cnr.iasi.saks.leetCodeDataset.mid.problem2433;

public class Solution {
    public int[] findArray(int[] A) { // Focal Method
        for (int i = A.length - 1; i > 0; --i)
            A[i] ^= A[i - 1];
        return A;
    }
}    
