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
    public ListNode mergeNodes(ListNode head) {
        ListNode temp = head;
        ListNode temp1 = head;
        int sum = temp.val;

        while(temp != null){
            if(temp.val == 0 && sum > 0){
                temp1 = temp1.next;
                temp1.val = sum;
                sum = temp.val;
            }

            sum += temp.val;
            temp = temp.next;

        }

        temp1.next = null;
        return head.next;
    }
}