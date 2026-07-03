/**
Class Fixed
**/
/**
 * Imported java.util.ArrayList;
 * Imported java.util.Arrays;
 * Imported java.util.List;
**/
package it.cnr.iasi.saks.leetCodeDataset.mid.problem1630;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Solution {
    public List<Boolean> checkArithmeticSubarrays(int[] nums, int[] l, int[] r) { // Focal Method
        List<Boolean> result = new ArrayList<>();
        for (int i = 0; i < l.length; ++i) {
            int[] sub = Arrays.copyOfRange(nums, l[i], r[i] + 1);
            Arrays.sort(sub);
            int diff = sub[1] - sub[0];
            boolean isArithmetic = true;
            for (int j = 2; j < sub.length; ++j) {
                if (sub[j] - sub[j - 1] != diff) {
                    isArithmetic = false;
                    break;
                }
            }
            result.add(isArithmetic);
        }
        return result;
    }
}
