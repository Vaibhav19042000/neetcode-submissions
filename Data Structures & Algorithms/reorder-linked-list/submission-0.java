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
    public void reorderList(ListNode head) {

        if(head == null || head.next == null) return;
        ListNode h1 = head;
        ListNode slow = head;
        ListNode fast = head;
        ListNode prev = null;

        // finding middle element of linkedlist
        while(fast != null && fast.next != null ){
            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }
        prev.next = null;
        // slow will point to next half starting and fast is the tail and prev is the tail of the first half and h1 is the starting of first half

        ListNode h2 = reverse(slow);

        merge(h1,h2);
    }

    private ListNode reverse(ListNode head){
        ListNode current = head;
        ListNode prev = null;

        while(current != null){
            ListNode next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        return prev;
    }

    private void merge(ListNode l1,ListNode l2){

        while(l1 != null){

        ListNode l1_next = l1.next;
        ListNode l2_next = l2.next;

        l1.next = l2;

        if(l1_next == null){
            break;
        }
        l2.next = l1_next;

        l1 = l1_next;
        l2 = l2_next;
    }

    }
}
