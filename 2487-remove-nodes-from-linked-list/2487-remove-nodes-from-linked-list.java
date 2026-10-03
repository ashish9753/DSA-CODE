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
            ListNode nextone = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextone;
        }
        return prev;
    }
    public ListNode removeNodes(ListNode head) {
        ListNode newhead = reverse(head);

        ListNode temp = newhead;
        ListNode temp1 = null;
        int max = Integer.MIN_VALUE;

        while(temp != null){
            if(temp.val >= max){
                if(temp1 == null) temp1 = newhead;
                else temp1 = temp1.next;

                temp1.val = temp.val;
                max = temp.val; 
            }

            temp = temp.next;
        }

        temp1.next = null;
        return reverse(newhead);
    }
}