/**
Class Fixed
**/
/**
	* Imported java.util.Arrays;
**/
package it.cnr.iasi.saks.leetCodeDataset.hard.problem1402;

import java.util.Arrays;

public class Solution {
    public int maxSatisfaction(int[] satisfaction) { // Focal Method
        Arrays.sort(satisfaction);
        int n = satisfaction.length;
        int presum = 0, res = 0;
        for (int i = n - 1; i >= 0; i--) {
            presum += satisfaction[i];
            if (presum < 0) {
                break;
            }
            res += presum;
        }
        return res;
    }
}