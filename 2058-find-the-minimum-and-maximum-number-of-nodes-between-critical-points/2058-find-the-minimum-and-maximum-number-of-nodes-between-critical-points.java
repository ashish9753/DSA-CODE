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
    public int[] nodesBetweenCriticalPoints(ListNode head) {

        int size = 0;
        ListNode temp = head.next;


        int[] result = new int[2];
        ListNode prev = head;

        temp = head.next;
        
        List<Integer> list = new ArrayList<>();
        int idx = 1;

        while(temp.next != null){
            if((prev.val < temp.val && temp.val > temp.next.val) || (temp.val < prev.val && temp.val < temp.next.val)){
                list.add(idx);
            }

            idx++;
            prev = temp;
            temp = temp.next;
        }

        if(list.size() < 2){
            result[0] = -1;
            result[1] = -1;
            return result;
        }

        int max = list.get(list.size() - 1) - list.get(0);

        // Minimum distance
        int min = Integer.MAX_VALUE;

        for (int i = 1; i < list.size(); i++) {
            min = Math.min(min, list.get(i) - list.get(i - 1));
        }

        result[0] = min;
        result[1] = max;

        return result;
    }
}