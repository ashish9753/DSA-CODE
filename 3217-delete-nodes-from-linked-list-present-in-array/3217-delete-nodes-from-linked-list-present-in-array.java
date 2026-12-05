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

        for (int x: num) {
            nums.add(x);
        }

        ListNode dummy = new ListNode(-1);
        dummy.next = head;

        ListNode temp = dummy;

        while(temp.next != null){
            if(nums.contains(temp.next.val)){
                temp.next = temp.next.next;
            }
            else{
                temp = temp.next;
            }
        }

        return dummy.next;
    }
}