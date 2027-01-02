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
    public ListNode swapPairs(ListNode head) {

        if(head == null || head.next == null) return head;
        
        ListNode temp1 = head;

        boolean headUpdated = false;

        ListNode prev = null;

        while(temp1 != null && temp1.next != null){
            
            ListNode temp2 = temp1.next;
            ListNode nextNode = temp2.next;

            temp2.next = temp1;
            temp1.next = nextNode;

            if(headUpdated == false){
                head = temp2;
                headUpdated = true;
            }
            else{
                prev.next = temp2;
            }

            prev = temp1;
            temp1 = temp1.next;
        }

        return head;
    }
}