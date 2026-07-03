/**
Class Fixed
**/
/**
 * Declared TreeNode in a separate file, original solution implicitly reported it.
 * Imported java.util.HashSet;
 * Imported java.util.Set;
**/
package it.cnr.iasi.saks.leetCodeDataset.mid.problem1261;

import java.util.HashSet;
import java.util.Set;

public class Solution {
    private Set<Integer> values = new HashSet<>();

    public Solution(TreeNode root) {
        recover(root, 0);
    }

    private void recover(TreeNode node, int val) {
        if (node == null) return;
        node.val = val;
        values.add(val);
        recover(node.left, 2 * val + 1);
        recover(node.right, 2 * val + 2);
    }

    public boolean find(int target) { // Focal Method
        return values.contains(target);
    }
}
