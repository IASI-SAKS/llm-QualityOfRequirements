/**
Class Fixed
**/
/**
 * Declared ListNode in a separate file, original solution implicitly reported it.
**/
package it.cnr.iasi.saks.leetCodeDataset.mid.problem237;
public class Solution {
    public void deleteNode(ListNode node) { // Focal Method
        node.val = node.next.val;
        node.next = node.next.next;
    }
}