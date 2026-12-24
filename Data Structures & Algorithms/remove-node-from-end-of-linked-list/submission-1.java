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
            ListNode temp1 = head;
            ListNode prev = null;
            int m = 0;
            ListNode curr = head;

            while(temp != null){
                    m++;
                    temp = temp.next;
            }

            if(m == 1) return null;

            if(m == n){
                ListNode next = curr.next;
                curr.next = null;
                curr = next;
                return curr;
            }

            while(m > 0){
                if(m == n && n == 1){
                    prev.next = null;
                    return temp1;
                }
                ListNode next = curr.next;
                if(m == n){
                    curr.next = null;
                    prev.next = next;
                    return temp1;
                }
               
                prev = curr;
                curr = next;
                m--;
            }
            return null;
    }
}
