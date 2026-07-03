package it.cnr.iasi.saks.leetCodeDataset.mid.problem2317;

public class Solution {
public int maximumXOR(int[] nums) { // Focal Method
        int res = 0;
        for (int a: nums)
            res |= a;
        return res;
    }
}
