/**
Class Fixed
**/
/**
 * Declared TreeNode in a separate file, original solution implicitly reported it.
**/
package it.cnr.iasi.saks.leetCodeDataset.mid.problem1315;
public class Solution {
    
    int sum = 0;
    
    public int sumEvenGrandparent(TreeNode root) { // Focal Method
        
        dfs(root, null, null);
        return sum;
    }
    
    private void dfs(TreeNode root, TreeNode parent, TreeNode gparent) {
        if (root == null) return;
        
        if (gparent != null && gparent.val % 2 == 0) {
            sum += root.val;
        }
        
        if (root.left != null) {
            dfs(root.left, root, parent);
        }
        
        if (root.right != null) {
            dfs(root.right, root, parent);
        }
    }
}
