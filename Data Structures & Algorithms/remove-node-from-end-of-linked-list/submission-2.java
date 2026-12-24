/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
            // first need to calculate the length of the linkedlist
            ListNode temp = head;
            ListNode prev = null;
            int m = 0;
            ListNode curr = head;

            while(temp != null){
                    m++;
                    temp = temp.next;
            }

            if(m == 1) return null;

            if(m == n){
               return head.next;
            }
            int pos = m - n;
            while(pos > 0){
            prev = curr;
            curr = curr.next;
            pos--;
            }

            prev.next = curr.next;
            return head;
    }
}
