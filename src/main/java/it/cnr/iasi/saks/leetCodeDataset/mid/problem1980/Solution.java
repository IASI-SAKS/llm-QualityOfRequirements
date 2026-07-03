package it.cnr.iasi.saks.leetCodeDataset.mid.problem1980;
public class Solution {
    public String findDifferentBinaryString(String[] nums) { // Focal Method
        StringBuilder ans= new StringBuilder();                  
        for(int i=0; i<nums.length; i++)  
            ans.append(nums[i].charAt(i) == '0' ? '1' : '0');              // Using ternary operator
        return ans.toString();
    }
}