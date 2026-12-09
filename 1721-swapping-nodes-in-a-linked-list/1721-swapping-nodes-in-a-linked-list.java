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
    public ListNode swapNodes(ListNode head, int k) {
        int n = 0;

        ListNode temp = head;

        while(temp != null){
            n++;
            temp = temp.next;
        }

        int last = n - k;

        ListNode lastptr = head;


        while(last > 0){
            lastptr = lastptr.next;
            last--;
        }



        ListNode firstptr = head;



        while( k > 1){
            firstptr = firstptr.next;
            k--;
        }



        int t = lastptr.val;
        lastptr.val = firstptr.val;
        firstptr.val = t;

        return head;
    }
}