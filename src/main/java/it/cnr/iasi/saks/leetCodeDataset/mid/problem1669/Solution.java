/**
Class Fixed
**/
/**
 * Moved the definition of ListNode in a separate file
 * imported Stack
**/
package it.cnr.iasi.saks.leetCodeDataset.mid.problem1669;
/**
 * Definition for singly-linked list.
 * public public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
public class Solution {
    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) { // Focal Method
        ListNode an=null;
        ListNode temp=list2;
        while(temp.next!=null){
            temp=temp.next;
        }
        ListNode t=list1;
        int i=0;
        while(i<b+1){
            if(i==a-1){
                an=t;
            }
            t=t.next;
            i++;
        }
        temp.next=t;
        an.next=list2;
        return list1;

    }
}