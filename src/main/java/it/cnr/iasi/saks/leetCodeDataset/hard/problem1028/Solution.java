/**
Class Fixed
**/
/**
 * Moved the definition of TreeNode in a separate file
 * Imported Stack
**/
package it.cnr.iasi.saks.leetCodeDataset.hard.problem1028;

import java.util.Stack;

public class Solution {
    public TreeNode recoverFromPreorder(String traversal) { // Focal Method
        Stack<TreeNode> stack = new Stack<>();
        int i = 0;

        while (i < traversal.length()) {
            int depth = 0;
            while (i < traversal.length() && traversal.charAt(i) == '-') {
                depth++;
                i++;
            }

            int num = 0;
            while (i < traversal.length() && Character.isDigit(traversal.charAt(i))) {
                num = num * 10 + (traversal.charAt(i) - '0');
                i++;
            }

            TreeNode node = new TreeNode(num);

            while (stack.size() > depth) {
                stack.pop();
            }

            if (!stack.isEmpty()) {
                if (stack.peek().left == null) {
                    stack.peek().left = node;
                } else {
                    stack.peek().right = node;
                }
            }

            stack.push(node);
        }

        return stack.get(0);
    }
}

