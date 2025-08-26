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
    static ListNode ReverseList(ListNode head) {
        ListNode curr = head;
        ListNode prev = null;
        while(curr != null){
            ListNode next1 = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next1;
        }
        return prev;
    }

    public boolean isPalindrome(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode newHead = ReverseList(slow.next);

        ListNode first = head;
        ListNode sec = newHead;
        while (sec != null) {
            if (first.val != sec.val) return false;
            first = first.next;
            sec = sec.next;
        }
        return true;
    }
}