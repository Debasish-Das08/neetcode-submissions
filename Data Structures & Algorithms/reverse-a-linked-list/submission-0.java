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
    public ListNode reverseList(ListNode head) {
      ListNode next ;
        ListNode prev = null;
        ListNode current = head;

        if(Objects.isNull(head))
        {
            return head;
        }

        while(current.next!=null) {
            next = current.next;
            current.next = prev;
            prev = current;
            current=next;
            
 }
        current.next = prev;
        head = current; 

        return head; 
    }
}
