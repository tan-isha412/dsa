class Solution {
    public ListNode sortList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode dum = new ListNode(-10001);
        dum.next = head;
        ListNode prev = dum.next;
        ListNode curr = dum.next.next;
        while (curr != null) 
        {
            if (prev.val <= curr.val) 
            {
                prev = curr;
                curr = curr.next;
                continue;
            }
            ListNode p = dum;
            ListNode h = dum.next;
            while (h != curr) 
            {
                if (h.val >= curr.val) {
                    ListNode next = curr.next; 
                    p.next = curr;
                    curr.next = h;
                    prev.next = next;          
                    curr = next;               
                    break;                     
                }
                p = h;
                h = h.next;
            }
        }
        return dum.next; // Fixed variable name
    }
}
