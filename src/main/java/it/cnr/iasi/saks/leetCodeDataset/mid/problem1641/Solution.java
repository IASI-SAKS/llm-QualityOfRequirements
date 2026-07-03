package it.cnr.iasi.saks.leetCodeDataset.mid.problem1641;
public class Solution {
    public int countVowelStrings(int n) { // Focal Method
        int a = 1;
        int e = 1;
        int i = 1;
        int o = 1;
        int u = 1;
        while(n-- > 1){
            a = a + e + i + o + u;
            e = e + i + o + u;
            i = i + o + u;
            o = o + u;
            u = u;
        }
        return a + e + i + o + u;
        
    }
}