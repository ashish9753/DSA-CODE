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
    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {

        ListNode p1 = list1;
        int idx = 1;

        while(p1 != null){
            if(idx == a) break;
            p1 = p1.next;
            idx++;
        }


        ListNode p2 = list1;
        idx = 0;

        while(p2 != null){
            if(idx == b+1) break;
            p2 = p2.next;
            idx++;
        }

        p1.next = list2;

        while(p1.next != null){
            p1 = p1.next;
        }

        p1.next = p2;

        return list1;
    }
}