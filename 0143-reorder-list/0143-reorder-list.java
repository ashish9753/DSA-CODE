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
    public ListNode reverse(ListNode head){
        ListNode curr = head;
        ListNode prev = null;

        while(curr != null){
            ListNode NextOne = curr.next;

            curr.next = prev;
            prev = curr;
            curr = NextOne;
        }
        return prev;
    }

    public void reorderList(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while(fast != null && fast.next!= null){
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode second = slow.next;
        slow.next = null;

        ListNode secrev = reverse(second);
        ListNode temp = head;

        while(temp != null && secrev != null){
            ListNode tempnext = temp.next;
            ListNode secnext = secrev.next;

            temp.next = secrev;
            secrev.next = tempnext;

            temp = tempnext;
            secrev = secnext;
        }
    }    
}