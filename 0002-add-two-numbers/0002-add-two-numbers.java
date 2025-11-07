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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        int carry = 0;
        ListNode temp1 = l1;
        ListNode temp2 = l2;
        ListNode dummy = new ListNode();
        ListNode d = dummy;
        while(temp1 != null && temp2 != null){
            int sum = carry;
            sum += temp1.val+temp2.val;
            ListNode newNode = new ListNode(sum%10);
            dummy.next = newNode;
            carry = sum/10;
            temp1 = temp1.next;
            temp2 = temp2.next;
            dummy = dummy.next;
        }
        while(temp1 != null){
            int sum = carry;
            sum += temp1.val;
            ListNode newNode = new ListNode(sum%10);
            dummy.next = newNode;
            carry = sum/10;
            temp1 = temp1.next;
            dummy = dummy.next;

        }
        while(temp2 != null){
            int sum = carry;
            sum += temp2.val;
            ListNode newNode = new ListNode(sum%10);
            dummy.next = newNode;
            carry = sum/10;
            temp2 = temp2.next;
            dummy = dummy.next;
        }
        if(carry > 0){
            ListNode newNode = new ListNode(carry);
            dummy.next = newNode;
        }

        return d.next;
    }
}