package it.cnr.iasi.saks.leetCodeDataset.mid.problem2221;
public class Solution {
    public int triangularSum(int[] nums) { // Focal Method
        return find(nums,nums.length);
    }
    
    private int find(int[] a, int n){
        if(n == 1)
            return a[0];
            
        for(int i=0;i<n-1;i++){
            a[i] = (a[i] + a[i+1])%10; 
        }
        return find(a,n-1);
    }
}
