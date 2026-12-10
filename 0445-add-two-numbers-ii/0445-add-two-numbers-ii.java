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
    public ListNode reverse(ListNode root){
        ListNode curr = root;
        ListNode prev = null;

        while(curr != null){
            ListNode nextNode = curr.next;

            curr.next = prev;
            prev = curr;
            curr = nextNode;
        }

        return prev;
    }
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode revL1 = reverse(l1);
        ListNode revL2 = reverse(l2);

        ListNode newNode = new ListNode(-1);

        ListNode temp = newNode;
        int carry = 0;

        while(revL1 != null && revL2 != null){
            int sum = revL1.val + revL2.val + carry;
            ListNode tempNode = new ListNode(sum%10);
            
            carry = sum/10;

            temp.next = tempNode;

            temp = temp.next;

            revL1 = revL1.next;
            revL2 = revL2.next;

        }

        while(revL1 != null){
            int sum = revL1.val + carry;
            ListNode tempNode = new ListNode(sum%10);
            
            carry = sum/10;
            temp.next = tempNode;

            temp = temp.next;

            revL1 = revL1.next;
        }

        while(revL2 != null){
            int sum = revL2.val + carry;
            ListNode tempNode = new ListNode(sum%10);
            
            carry = sum/10;
            temp.next = tempNode;
            
            temp = temp.next;

            revL2 = revL2.next;
        }

        if(carry != 0){
            ListNode tempNode = new ListNode(carry);
            temp.next = tempNode;
            temp = temp.next;
        }

        newNode = newNode.next;

        return reverse(newNode);

    }
}