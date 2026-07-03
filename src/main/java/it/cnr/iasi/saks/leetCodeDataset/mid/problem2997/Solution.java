package it.cnr.iasi.saks.leetCodeDataset.mid.problem2997;

public class Solution {
    public int minOperations(int[] A, int k) { // Focal Method
        for (int a : A)
            k ^= a;
        return Integer.bitCount(k);
    }
}    
