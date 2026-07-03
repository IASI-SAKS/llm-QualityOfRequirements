package it.cnr.iasi.saks.leetCodeDataset.mid.problem2275;

public class Solution {
    public int largestCombination(int[] A) { // Focal Method
        int res = 0, cur = 0;
        for (int i = 1; i <= 10000000; i <<= 1) {
            cur = 0;
            for (int a : A)
                if ((a & i) > 0)
                    cur++;
            res = Math.max(res, cur);
        }
        return res;
    }
}    
