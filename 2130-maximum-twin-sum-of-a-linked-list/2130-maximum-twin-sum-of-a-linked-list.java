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
    public int n = 0;
    public ListNode reverse(ListNode head) {
        ListNode curr = head;
        ListNode prev = null;

        while (curr != null) {
            n++;
            ListNode next = curr.next;

            curr.next = prev;
            prev = curr;
            curr = next;
        }

        return prev;
    }

    public int pairSum(ListNode head) {

        ListNode dummy = new ListNode(0);
        ListNode curr = head;
        ListNode tail = dummy;

        while (curr != null) {

            ListNode newNode = new ListNode(curr.val);

            tail.next = newNode;
            tail = newNode;

            curr = curr.next;
        }
        dummy = dummy.next;
        dummy = reverse(dummy);

        int max = Integer.MIN_VALUE;
        ListNode p1 = head;
        ListNode p2 = dummy;

        for(int i = 0; i<n/2; i++){
            max = Math.max(max, p1.val+p2.val);

            p1 = p1.next;
            p2 = p2.next;
        }
        
        return max;
    }
}