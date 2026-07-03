/**
Class Fixed
**/
/**
 * Declared TreeNode in a separate file, original solution implicitly reported it.
**/
package it.cnr.iasi.saks.leetCodeDataset.mid.problem1123;
public class Solution {
	public TreeNode lcaDeepestLeaves(TreeNode root) { // Focal Method
		if(root == null){
			return null;
		}

		int left = height(root.left);
		int right = height(root.right);
		if(left == right){
			return root;
		}else if(left > right){
			return lcaDeepestLeaves(root.left);
		}else{
			return lcaDeepestLeaves(root.right);
		}
	}

	private int height(TreeNode root){
		if(root == null){
			return 0;
		}
		return 1 + Math.max(height(root.left), height(root.right));
	}
}