package it.cnr.iasi.saks.leetCodeDataset.mid.problem1780;
public class Solution {
    public boolean checkPowersOfThree(int n) { // Focal Method
        String base3 = Integer.toString(n, 3);
        
        return !base3.contains("2");
    }
}