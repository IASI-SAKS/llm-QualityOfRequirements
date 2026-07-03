/**
Class Fixed
**/
/**
 * Declared TreeNode in a separate file, original solution reported it commented
**/
package it.cnr.iasi.saks.leetCodeDataset.mid.problem1038;
public class Solution {
    private int sum = 0;
    
    public TreeNode bstToGst(TreeNode root) { // Focal Method  
        if (root != null) {
            bstToGst(root.right);  // Traverse the right subtree
            sum += root.val;  // Update the sum
            root.val = sum;  // Update the current node's value
            bstToGst(root.left);  // Traverse the left subtree
        }
        return root;
    }
}