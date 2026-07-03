/**
Class Fixed
**/
/**
 * Imported java.util.List;
**/
package it.cnr.iasi.saks.leetCodeDataset.mid.problem2125;

import java.util.List;

public class Solution {
    public int numberOfBeams(List<String> bank) { // Focal Method
        int ans = 0, temp = 0;
        for (String str : bank) {
            int n = str.replaceAll("[^1]", "").length();
            if (n == 0) continue;
            ans += temp * n;
            temp = n;
        }
        return ans;
    }
}

