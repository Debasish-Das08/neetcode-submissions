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
    public ListNode mergeTwoLists(ListNode n1, ListNode n2) {
       
      ListNode response = new ListNode();
        ListNode sortedList = response;
        while (n1 != null && n2 != null) {
            if (n1.val < n2.val) {
                sortedList.next = n1;
                n1 = n1.next;
            } else {
                sortedList.next = n2;
                n2 = n2.next;
            }
            sortedList = sortedList.next;
        }

        if (n2 != null) {
            sortedList.next = n2;
        }
        if (n1 != null) {
            sortedList.next = n1;
        }
       
        return response.next;
    }
}