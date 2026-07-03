/**
Class Fixed
**/
/**
 * Declared TreeNode in a separate file, original solution got it commented
**/
package it.cnr.iasi.saks.leetCodeDataset.mid.problem1008;
/**
 * Definition for a binary tree node.
 * public public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Solution {
    public TreeNode bstFromPreorder(int[] preorder) { // Focal Method
     return helper(preorder, 0, preorder.length - 1);   
    }
    
    private TreeNode helper(int[] preorder, int start, int end) {
        if(start > end) return null;
        
        TreeNode node = new TreeNode(preorder[start]);
        int i;
        for(i=start;i<=end;i++) {
        if(preorder[i] > node.val)
            break;
        }
        
        node.left = helper(preorder, start+1, i-1);
        node.right = helper(preorder, i, end);
        return node;
        
        
        
    }
    
    
}