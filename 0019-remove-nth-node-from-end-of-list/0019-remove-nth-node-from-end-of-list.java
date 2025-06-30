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
        ListNode temp = head;
        int len = 0;
        while (temp != null){
            len++;
            temp = temp.next;
        }
        temp = head;
        int rem = len-n+1;
        if(head.next == null){
            head = null;
        }
        else if(n==len){
            head = head.next;
        }
        else{
            for(int i=1; i<rem-1; i++){
            temp = temp.next;
        }
        temp.next = temp.next.next;
        }
        return head;
    }
}