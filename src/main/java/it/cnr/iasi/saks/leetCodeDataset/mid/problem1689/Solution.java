package it.cnr.iasi.saks.leetCodeDataset.mid.problem1689;

public class Solution {
    public int minPartitions(String n) { // Focal Method
        int res = 0;
        for (int i = 0; i < n.length(); ++i)
            res = Math.max(res, n.charAt(i) - '0');
        return res;
    }
}    
