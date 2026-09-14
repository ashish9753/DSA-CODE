class Solution {
    public ListNode reverse(ListNode head){
        ListNode curr = head;
        ListNode prev = null;

        while(curr != null){
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }

    public ListNode reverseKGroup(ListNode head, int k) {

        if (head == null || k == 1) return head;

        int count = 0;
        ListNode start = head;
        ListNode end = head;

        boolean headupdated = false;

        ListNode prev = null; 

        while(end != null){
            count++;

            if(count == k){
                ListNode next = end.next;
                end.next = null;

                ListNode newOne = reverse(start);

                if(!headupdated){
                    head = newOne;
                    headupdated = true;
                } else {
                    prev.next = newOne; 
                }

                prev = start; 

                start.next = next; 
                start = next;
                end = start;

                count = 0;
            } 
            else { 
                end = end.next; 
            }
        }

        return head;
    }
}