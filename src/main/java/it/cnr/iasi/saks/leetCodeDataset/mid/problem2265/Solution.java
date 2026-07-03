/**
Class Fixed
**/
/**
 * Declared TreeNode in a separate file, original solution implicitly reported it.
**/
package it.cnr.iasi.saks.leetCodeDataset.mid.problem2265;

public class Solution {
    int res = 0;
    public int averageOfSubtree(TreeNode root) { // Focal Method
        dfs(root);
        return res;
    }
    
    private int[] dfs(TreeNode node) {
        if(node == null) {
            return new int[] {0,0};
        }
        
        int[] left = dfs(node.left);
        int[] right = dfs(node.right);
        
        int currSum = left[0] + right[0] + node.val;
        int currCount = left[1] + right[1] + 1;
        
        if(currSum / currCount == node.val) {
            res++;
        }
            
        return new int[] {currSum, currCount};
    }
}
