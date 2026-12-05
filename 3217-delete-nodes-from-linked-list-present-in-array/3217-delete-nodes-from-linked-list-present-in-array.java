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
    public ListNode modifiedList(int[] num, ListNode head) {

        HashSet<Integer> nums = new HashSet<>();

        for (int i = 0; i < num.length; i++) {
            nums.add(num[i]);
        }

        while (head != null && nums.contains(head.val)) {
            head = head.next;
        }

        ListNode temp = head;
        ListNode temp1 = head;

        while (temp1 != null) {

            ListNode nextNode = temp1.next;

            if (!nums.contains(temp1.val)) {
                temp.next = temp1;
                temp = temp.next;
            }

            temp1 = nextNode;
        }

        if (temp != null) {
            temp.next = null;
        }

        return head;
    }
}